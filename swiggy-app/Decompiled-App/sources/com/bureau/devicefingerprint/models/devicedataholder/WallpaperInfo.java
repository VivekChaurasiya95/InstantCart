package com.bureau.devicefingerprint.models.devicedataholder;

import androidx.compose.ui.unit.a;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B7\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcom/bureau/devicefingerprint/models/devicedataholder/WallpaperInfo;", "", "imageHash", "", "isLiveWallpaper", "", "liveWallpaperServiceInfo", "liveWallpaperSettingsInfo", "liveWallpaperPackageName", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getImageHash", "()Ljava/lang/String;", "()Z", "getLiveWallpaperPackageName", "getLiveWallpaperServiceInfo", "getLiveWallpaperSettingsInfo", "devicefingerprint_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class WallpaperInfo {

    @NotNull
    private final String imageHash;
    private final boolean isLiveWallpaper;

    @NotNull
    private final String liveWallpaperPackageName;

    @NotNull
    private final String liveWallpaperServiceInfo;

    @NotNull
    private final String liveWallpaperSettingsInfo;

    public /* synthetic */ WallpaperInfo(String str, boolean z, String str2, String str3, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? "" : str4);
    }

    @NotNull
    public final String getImageHash() {
        return this.imageHash;
    }

    @NotNull
    public final String getLiveWallpaperPackageName() {
        return this.liveWallpaperPackageName;
    }

    @NotNull
    public final String getLiveWallpaperServiceInfo() {
        return this.liveWallpaperServiceInfo;
    }

    @NotNull
    public final String getLiveWallpaperSettingsInfo() {
        return this.liveWallpaperSettingsInfo;
    }

    /* JADX INFO: renamed from: isLiveWallpaper, reason: from getter */
    public final boolean getIsLiveWallpaper() {
        return this.isLiveWallpaper;
    }

    public WallpaperInfo(@NotNull String str, boolean z, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        a.D(str, str2, str3, str4);
        this.imageHash = str;
        this.isLiveWallpaper = z;
        this.liveWallpaperServiceInfo = str2;
        this.liveWallpaperSettingsInfo = str3;
        this.liveWallpaperPackageName = str4;
    }

    public WallpaperInfo() {
        this(null, false, null, null, null, 31, null);
    }
}
