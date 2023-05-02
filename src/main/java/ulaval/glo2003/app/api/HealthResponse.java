package ulaval.glo2003.app.api;

public class HealthResponse {

  public final boolean api;
  public final boolean db;

  public HealthResponse(boolean api, boolean db) {
    this.api = api;
    this.db = db;
  }
}
