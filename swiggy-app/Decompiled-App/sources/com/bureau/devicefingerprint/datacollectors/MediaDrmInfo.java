package com.bureau.devicefingerprint.datacollectors;

import androidx.annotation.Keep;
import androidx.camera.camera2.internal.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/bureau/devicefingerprint/datacollectors/MediaDrmInfo;", "", "id", "", "dsl", "(Ljava/lang/String;Ljava/lang/String;)V", "getDsl", "()Ljava/lang/String;", "getId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "devicefingerprint_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class MediaDrmInfo {
    private final String dsl;

    @NotNull
    private final String id;

    public MediaDrmInfo(@NotNull String str, String str2) {
        str.getClass();
        this.id = str;
        this.dsl = str2;
    }

    public static /* synthetic */ MediaDrmInfo copy$default(MediaDrmInfo mediaDrmInfo, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = mediaDrmInfo.id;
        }
        if ((i2 & 2) != 0) {
            str2 = mediaDrmInfo.dsl;
        }
        return mediaDrmInfo.copy(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDsl() {
        return this.dsl;
    }

    @NotNull
    public final MediaDrmInfo copy(@NotNull String id, String dsl) {
        id.getClass();
        return new MediaDrmInfo(id, dsl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MediaDrmInfo)) {
            return false;
        }
        MediaDrmInfo mediaDrmInfo = (MediaDrmInfo) other;
        return Intrinsics.e(this.id, mediaDrmInfo.id) && Intrinsics.e(this.dsl, mediaDrmInfo.dsl);
    }

    public final String getDsl() {
        return this.dsl;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.dsl;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return l.q("MediaDrmInfo(id=", this.id, ", dsl=", this.dsl, ")");
    }
}
