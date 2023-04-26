package ulaval.glo2003.app.api;

public class HealthResponse {

  public final boolean apiStatus;
  public final boolean dbStatus;

  public HealthResponse(boolean apiStatus, boolean dbStatus) {
    this.apiStatus = apiStatus;
    this.dbStatus = dbStatus;
  }
}
