package gr.hua.dit.petCare.core.service.model;

public record UserRegistrationResult(
        boolean created,
        String reason,
        UserView userView
) {
    public static UserRegistrationResult success(final UserView userView) {
        if (userView == null) throw new NullPointerException();
        return new UserRegistrationResult(true, null, userView);
    }

    public static UserRegistrationResult fail(final String reason) {
        if (reason == null) throw new NullPointerException();
        if (reason.isBlank()) throw new IllegalArgumentException();
        return new UserRegistrationResult(false, reason, null);
    }
}
