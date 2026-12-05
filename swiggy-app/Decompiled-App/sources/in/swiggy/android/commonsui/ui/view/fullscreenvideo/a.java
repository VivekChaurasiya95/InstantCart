package in.swiggy.android.commonsui.ui.view.fullscreenvideo;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.navigation.g;
import com.google.gson.internal.c;
import defpackage.w;
import in.swiggy.android.commonsui.view.video.ExoPlayerData;
import in.swiggy.android.commonsui.view.video.ExoPlayerEventData;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ExoPlayerData f32490a;
    public final ExoPlayerEventData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f32491c;

    public a(ExoPlayerData exoPlayerData, ExoPlayerEventData exoPlayerEventData, boolean z) {
        this.f32490a = exoPlayerData;
        this.b = exoPlayerEventData;
        this.f32491c = z;
    }

    @NotNull
    public static final a fromBundle(@NotNull Bundle bundle) {
        bundle.getClass();
        bundle.setClassLoader(a.class.getClassLoader());
        ExoPlayerEventData exoPlayerEventData = null;
        if (!bundle.containsKey("exoPlayerData")) {
            c.t("Required argument \"exoPlayerData\" is missing and does not have an android:defaultValue");
            return null;
        }
        if (!Parcelable.class.isAssignableFrom(ExoPlayerData.class) && !Serializable.class.isAssignableFrom(ExoPlayerData.class)) {
            kotlinx.io.a.y(ExoPlayerData.class.getName().concat(" must implement Parcelable or Serializable or must be an Enum."));
            return null;
        }
        ExoPlayerData exoPlayerData = (ExoPlayerData) bundle.get("exoPlayerData");
        if (exoPlayerData == null) {
            c.t("Argument \"exoPlayerData\" is marked as non-null but was passed a null value.");
            return null;
        }
        if (bundle.containsKey("exoPlayerEventData")) {
            if (!Parcelable.class.isAssignableFrom(ExoPlayerEventData.class) && !Serializable.class.isAssignableFrom(ExoPlayerEventData.class)) {
                kotlinx.io.a.y(ExoPlayerEventData.class.getName().concat(" must implement Parcelable or Serializable or must be an Enum."));
                return null;
            }
            exoPlayerEventData = (ExoPlayerEventData) bundle.get("exoPlayerEventData");
        }
        return new a(exoPlayerData, exoPlayerEventData, bundle.containsKey("isHorizontal") ? bundle.getBoolean("isHorizontal") : false);
    }

    public final boolean a() {
        return this.f32491c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f32490a.equals(aVar.f32490a) && Intrinsics.e(this.b, aVar.b) && this.f32491c == aVar.f32491c;
    }

    public final int hashCode() {
        int iHashCode = this.f32490a.hashCode() * 31;
        ExoPlayerEventData exoPlayerEventData = this.b;
        return Boolean.hashCode(this.f32491c) + ((iHashCode + (exoPlayerEventData == null ? 0 : exoPlayerEventData.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FullScreenVideoActivityV2Args(exoPlayerData=");
        sb.append(this.f32490a);
        sb.append(", exoPlayerEventData=");
        sb.append(this.b);
        sb.append(", isHorizontal=");
        return w.q(sb, this.f32491c, ")");
    }
}
