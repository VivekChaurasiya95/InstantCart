package in.swiggy.android.apputils.models;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001a\u0010\u000b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u001a\u0010\u0010\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f¨\u0006\u0011"}, d2 = {"Lin/swiggy/android/apputils/models/h;", "", "", "a", "J", "()J", "duration", "", "b", "I", "()I", "frequency", "", "c", "Ljava/lang/String;", "()Ljava/lang/String;", EntityTileTextContainer.TITLE, "apputils"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("duration")
    private final long duration;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("frequency")
    private final int frequency;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName(EntityTileTextContainer.TITLE)
    @NotNull
    private final String title;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getDuration() {
        return this.duration;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getFrequency() {
        return this.frequency;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.duration == hVar.duration && this.frequency == hVar.frequency && Intrinsics.e(this.title, hVar.title);
    }

    public final int hashCode() {
        return this.title.hashCode() + l.b(this.frequency, Long.hashCode(this.duration) * 31, 31);
    }

    public final String toString() {
        long j2 = this.duration;
        int i2 = this.frequency;
        String str = this.title;
        StringBuilder sb = new StringBuilder("TooltipData(duration=");
        sb.append(j2);
        sb.append(", frequency=");
        sb.append(i2);
        return w.p(sb, ", title=", str, ")");
    }
}
