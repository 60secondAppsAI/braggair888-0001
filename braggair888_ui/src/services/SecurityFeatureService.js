import http from "../http-common"; 

class SecurityFeatureService {
  getAllSecurityFeatures(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/securityFeature/securityFeatures`, searchDTO);
  }
 

  get(securityFeatureId) {
    return this.getRequest(`/securityFeature/${securityFeatureId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/securityFeature?field=${matchData}`, null);
  }

  addSecurityFeature(data) {
    return http.post("/securityFeature/addSecurityFeature", data);
  }

  update(data) {
  	return http.post("/securityFeature/updateSecurityFeature", data);
  }
  
  uploadImage(data,securityFeatureId) {
  	return http.postForm("/securityFeature/uploadImage/"+securityFeatureId, data);
  }




	postRequest(url, data) {
		return http.post(url, data);
      };

	getRequest(url, params) {
        return http.get(url, {
        	params: params
        });
    };

}

export default new SecurityFeatureService();
