<template> 


    <div>
        <div class="row card-container">
            <div class="col securityFeature-card" v-for="securityFeature in securityFeatures" :key="securityFeature.securityFeatureId">
                <div class="securityFeature-info">
                
                         <div class="securityFeature-image">
                            <img :src="require('@/assets/a01.png')" alt="SecurityFeature image" class="securityFeature-img" />
                        </div>

        		<div class="securityFeature-name"><a :href="'#securityFeature/' +  securityFeature.securityFeatureId"  target="_blank" class="securityFeature-link">{{ securityFeature.name }}</a></div>
		  	        		<div class="securityFeature-detail">{{ securityFeature.description }}</div>
	  
                </div>
            </div>
        </div>
    </div>
</template>
  
<script>

export default {
    components: {
    },
    props: {
        securityFeatures: Array,
    },

    methods: {

    },
};
</script>
  
<style scoped>
.card-container {
    display: flex;
    column-gap: 15px;
    flex-wrap: wrap;
    margin: 5px;

}

.card {
    max-width: 230px;

}

.securityFeature-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.securityFeature-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.securityFeature-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.securityFeature-info {
    margin-top: 0px;
}

.securityFeature-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.securityFeature-details p {
    margin-top: 0px;
    text-align: left;
}

.securityFeature-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.securityFeature-image {
	height: 200px;

}

.securityFeature-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
