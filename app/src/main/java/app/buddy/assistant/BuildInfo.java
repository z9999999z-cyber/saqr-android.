package app.buddy.assistant;

/** Single source of the app version; read by build.sh and app/build.gradle.kts. */
final class BuildInfo {
    static final String VERSION = "2.9.0";
    /** The installed app's package name (applicationId), which differs from the Java package. */
    static final String APP_ID = "ae.saqr.assistant";
    static final int VERSION_CODE = 496;

    private BuildInfo() {
    }
}
