package be.kdg.prog6.waterside.domain;

public class Vessel {
    private final VesselNumber vesselNumber;

    public Vessel(VesselNumber vesselNumber) {
        this.vesselNumber = vesselNumber;
    }

    public VesselNumber getVesselNumber() {
        return vesselNumber;
    }
}
