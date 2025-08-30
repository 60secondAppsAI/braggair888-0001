<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card class="card-plain">
          <!-- <template slot="header">
            <h4 class="card-title">Table on Plain Background</h4>
            <p class="category">Here is a subtitle for this table</p>
          </template>-->
          <div class="table-full-width text-left">
            <securityFeature-table
            v-if="securityFeatures && securityFeatures.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:securityFeatures="securityFeatures"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-security-features="getAllSecurityFeatures"
             >

            </securityFeature-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import SecurityFeatureTable from "@/components/SecurityFeatureTable";
import SecurityFeatureService from "../services/SecurityFeatureService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    SecurityFeatureTable,
  },
  data() {
    return {
      securityFeatures: [],
	  totalElements: 0,
      page: 0,
      searchQuery: '',     
      table1: {
        title: "Simple Table",
        columns: [...tableColumns],
        data: [...tableData],
      },
    };
  },
  methods: {
    async getAllSecurityFeatures(sortBy='securityFeatureId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await SecurityFeatureService.getAllSecurityFeatures(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.securityFeatures.length) {
					this.securityFeatures = response.data.securityFeatures;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching securityFeatures:", error);
        }
        
      } catch (error) {
        console.error("Error fetching securityFeature details:", error);
      }
    },
  },
  mounted() {
    this.getAllSecurityFeatures();
  },
  created() {
    this.$root.$on('searchQueryForSecurityFeaturesChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllSecurityFeatures();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllSecurityFeatures('securityFeatureId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
