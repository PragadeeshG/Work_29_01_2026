package com.test1;

public class DigitalDocCatSearchResult {
	private long searchResultId;
	private long searchRequestId;
	private long totalRecordsFound;
	private long recordsReturned;
	private long searchExecutionTimeMs;
	private String resultSummary;
	private String topMatchedDocumentCode;
	private String topMatchedDocumentTitle;
	private String relevanceScore;
	private String generatedBy;
	private String generatedString;
	private String cacheHit;
	private String status;
	private String responseTime;

	public DigitalDocCatSearchResult() {

	}

	public DigitalDocCatSearchResult(long searchResultId, long searchRequestId, long totalRecordsFound,
			long recordsReturned, long searchExecutionTimeMs, String resultSummary, String topMatchedDocumentCode,
			String topMatchedDocumentTitle, String relevanceScore, String generatedBy, String generatedString,
			String cacheHit, String status, String responseTime) {
		super();
		this.searchResultId = searchResultId;
		this.searchRequestId = searchRequestId;
		this.totalRecordsFound = totalRecordsFound;
		this.recordsReturned = recordsReturned;
		this.searchExecutionTimeMs = searchExecutionTimeMs;
		this.resultSummary = resultSummary;
		this.topMatchedDocumentCode = topMatchedDocumentCode;
		this.topMatchedDocumentTitle = topMatchedDocumentTitle;
		this.relevanceScore = relevanceScore;
		this.generatedBy = generatedBy;
		this.generatedString = generatedString;
		this.cacheHit = cacheHit;
		this.status = status;
		this.responseTime = responseTime;
	}

	public long getSearchResultId() {
		return searchResultId;
	}

	public void setSearchResultId(long searchResultId) {
		this.searchResultId = searchResultId;
	}

	public long getSearchRequestId() {
		return searchRequestId;
	}

	public void setSearchRequestId(long searchRequestId) {
		this.searchRequestId = searchRequestId;
	}

	public long getTotalRecordsFound() {
		return totalRecordsFound;
	}

	public void setTotalRecordsFound(long totalRecordsFound) {
		this.totalRecordsFound = totalRecordsFound;
	}

	public long getRecordsReturned() {
		return recordsReturned;
	}

	public void setRecordsReturned(long recordsReturned) {
		this.recordsReturned = recordsReturned;
	}

	public long getSearchExecutionTimeMs() {
		return searchExecutionTimeMs;
	}

	public void setSearchExecutionTimeMs(long searchExecutionTimeMs) {
		this.searchExecutionTimeMs = searchExecutionTimeMs;
	}

	public String getResultSummary() {
		return resultSummary;
	}

	public void setResultSummary(String resultSummary) {
		this.resultSummary = resultSummary;
	}

	public String getTopMatchedDocumentCode() {
		return topMatchedDocumentCode;
	}

	public void setTopMatchedDocumentCode(String topMatchedDocumentCode) {
		this.topMatchedDocumentCode = topMatchedDocumentCode;
	}

	public String getTopMatchedDocumentTitle() {
		return topMatchedDocumentTitle;
	}

	public void setTopMatchedDocumentTitle(String topMatchedDocumentTitle) {
		this.topMatchedDocumentTitle = topMatchedDocumentTitle;
	}

	public String getRelevanceScore() {
		return relevanceScore;
	}

	public void setRelevanceScore(String relevanceScore) {
		this.relevanceScore = relevanceScore;
	}

	public String getGeneratedBy() {
		return generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public String getGeneratedString() {
		return generatedString;
	}

	public void setGeneratedString(String generatedString) {
		this.generatedString = generatedString;
	}

	public String getCacheHit() {
		return cacheHit;
	}

	public void setCacheHit(String cacheHit) {
		this.cacheHit = cacheHit;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getResponseTime() {
		return responseTime;
	}

	public void setResponseTime(String responseTime) {
		this.responseTime = responseTime;
	}

}
