package ulaval.glo2003.app.api;

public class HealthResponse {

  private final boolean apiStatus;
  private final boolean dbStatus;

  public HealthResponse(boolean apiStatus, boolean dbStatus) {
    this.apiStatus = apiStatus;
    this.dbStatus = dbStatus;
  }

  public boolean getApiStatus() {
    return apiStatus;
  }

  public boolean getDbStatus() {
    return dbStatus;
  }
}
