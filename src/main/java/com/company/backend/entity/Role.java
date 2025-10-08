package com.company.backend.entity;

/**
 * Role Enum - Defines all available roles in the system
 * This enum makes role management type-safe and easier to refactor
 *
 * CURRENT ROLES:
 * - ROLE_USER: Standard users with basic access
 * - ROLE_ADMIN: Administrators with full system access
 *
 * HOW TO REUSE IN DIFFERENT PROJECTS:
 * Simply modify the enum values to match your project's roles
 * Example: For an e-commerce system, you might have:
 * ROLE_CUSTOMER, ROLE_SELLER, ROLE_ADMIN, ROLE_SUPPORT
 *
 * @author Senior Java Developer
 * @version 2.0
 */
public enum Role {

    /**
     * Standard User role - Basic system access
     * Can access standard features and submit requests
     */
    ROLE_USER("ROLE_USER", "User", "Standard user with basic system access"),

    /**
     * Administrator role - Full system access
     * Can manage users, view all data, configure system settings, and access admin features
     */
    ROLE_ADMIN("ROLE_ADMIN", "Administrator", "Full system access with all privileges");

    private final String roleName;
    private final String displayName;
    private final String description;

    Role(String roleName, String displayName, String description) {
        this.roleName = roleName;
        this.displayName = displayName;
        this.description = description;
    }

    public String getRoleName() {
        return roleName;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getDescription() {
        return description;
    }

    /**
     * Get Role enum from string role name
     * Useful for converting string roles to enum
     */
    public static Role fromString(String roleName) {
        for (Role role : Role.values()) {
            if (role.getRoleName().equalsIgnoreCase(roleName)) {
                return role;
            }
        }
        throw new IllegalArgumentException("No role found with name: " + roleName);
    }

    /**
     * Check if a role name is valid
     */
    public static boolean isValidRole(String roleName) {
        try {
            fromString(roleName);
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    /**
     * Get all role names as a comma-separated string
     */
    public static String getAllRoleNames() {
        StringBuilder sb = new StringBuilder();
        for (Role role : Role.values()) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(role.getRoleName());
        }
        return sb.toString();
    }

    @Override
    public String toString() {
        return this.roleName;
    }
}
