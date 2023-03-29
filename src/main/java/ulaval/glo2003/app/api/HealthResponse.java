package ulaval.glo2003.app.api;

public class HealthResponse {

  private boolean apiStatus;
  private boolean dbStatus;

  public HealthResponse(boolean apiStatus, boolean dbStatus) {
    this.apiStatus = apiStatus;
    this.dbStatus = dbStatus;
  }

  public boolean getApiStatus() {
    return apiStatus;
  }

  public void setApiStatus(boolean apiStatus) {
    this.apiStatus = apiStatus;
  }

  public boolean getDbStatus() {
    return dbStatus;
  }

  public void setDbStatus(boolean dbStatus) {
    this.dbStatus = dbStatus;
  }
}
