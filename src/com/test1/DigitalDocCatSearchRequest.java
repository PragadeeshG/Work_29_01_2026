package com.test1;

public class DigitalDocCatSearchRequest {
	private long searchRequestId;
	private long catalogueId;
	private String searchQuery;
	private String filterCategory;
	private String filterDocumentType;
	private String filterLanguage;
	private String filterClassificationLevel;
	private String sortBy;
	private String sortDirection;
	private long pageNumber;
	private long pageSize;
	private String requestString;
	private String status;

	public DigitalDocCatSearchRequest() {

	}

	public DigitalDocCatSearchRequest(long searchRequestId, long catalogueId, String searchQuery, String filterCategory,
			String filterDocumentType, String filterLanguage, String filterClassificationLevel, String sortBy,
			String sortDirection, long pageNumber, long pageSize, String requestString, String status) {
		super();
		this.searchRequestId = searchRequestId;
		this.catalogueId = catalogueId;
		this.searchQuery = searchQuery;
		this.filterCategory = filterCategory;
		this.filterDocumentType = filterDocumentType;
		this.filterLanguage = filterLanguage;
		this.filterClassificationLevel = filterClassificationLevel;
		this.sortBy = sortBy;
		this.sortDirection = sortDirection;
		this.pageNumber = pageNumber;
		this.pageSize = pageSize;
		this.requestString = requestString;
		this.status = status;
	}

	public long getSearchRequestId() {
		return searchRequestId;
	}

	public void setSearchRequestId(long searchRequestId) {
		this.searchRequestId = searchRequestId;
	}

	public long getCatalogueId() {
		return catalogueId;
	}

	public void setCatalogueId(long catalogueId) {
		this.catalogueId = catalogueId;
	}

	public String getSearchQuery() {
		return searchQuery;
	}

	public void setSearchQuery(String searchQuery) {
		this.searchQuery = searchQuery;
	}

	public String getFilterCategory() {
		return filterCategory;
	}

	public void setFilterCategory(String filterCategory) {
		this.filterCategory = filterCategory;
	}

	public String getFilterDocumentType() {
		return filterDocumentType;
	}

	public void setFilterDocumentType(String filterDocumentType) {
		this.filterDocumentType = filterDocumentType;
	}

	public String getFilterLanguage() {
		return filterLanguage;
	}

	public void setFilterLanguage(String filterLanguage) {
		this.filterLanguage = filterLanguage;
	}

	public String getFilterClassificationLevel() {
		return filterClassificationLevel;
	}

	public void setFilterClassificationLevel(String filterClassificationLevel) {
		this.filterClassificationLevel = filterClassificationLevel;
	}

	public String getSortBy() {
		return sortBy;
	}

	public void setSortBy(String sortBy) {
		this.sortBy = sortBy;
	}

	public String getSortDirection() {
		return sortDirection;
	}

	public void setSortDirection(String sortDirection) {
		this.sortDirection = sortDirection;
	}

	public long getPageNumber() {
		return pageNumber;
	}

	public void setPageNumber(long pageNumber) {
		this.pageNumber = pageNumber;
	}

	public long getPageSize() {
		return pageSize;
	}

	public void setPageSize(long pageSize) {
		this.pageSize = pageSize;
	}

	public String getRequestString() {
		return requestString;
	}

	public void setRequestString(String requestString) {
		this.requestString = requestString;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

}
