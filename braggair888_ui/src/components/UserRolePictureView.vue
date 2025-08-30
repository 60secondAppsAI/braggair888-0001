<template> 


    <div>
        <div class="row card-container">
            <div class="col userRole-card" v-for="userRole in userRoles" :key="userRole.userRoleId">
                <div class="userRole-info">
                
                         <div class="userRole-image">
                            <img :src="require('@/assets/a01.png')" alt="UserRole image" class="userRole-img" />
                        </div>

  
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
        userRoles: Array,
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

.userRole-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.userRole-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.userRole-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.userRole-info {
    margin-top: 0px;
}

.userRole-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.userRole-details p {
    margin-top: 0px;
    text-align: left;
}

.userRole-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.userRole-image {
	height: 200px;

}

.userRole-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
