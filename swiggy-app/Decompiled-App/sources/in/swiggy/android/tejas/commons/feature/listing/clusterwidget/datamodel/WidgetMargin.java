package in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0087\b\u0018\u0000 \r2\u00020\u0001:\u0001\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006¨\u0006\u000f"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/listing/clusterwidget/datamodel/WidgetMargin;", "Landroid/os/Parcelable;", "", ComposeSessionReplayConstants.CSS.TOP, "I", "f", "()I", "end", "c", "bottom", "b", "start", "e", "Companion", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class WidgetMargin implements Parcelable {
    private final int bottom;
    private final int end;
    private final int start;
    private final int top;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);

    @NotNull
    public static final Parcelable.Creator<WidgetMargin> CREATOR = new b();

    /* JADX INFO: renamed from: default, reason: not valid java name */
    @NotNull
    private static final WidgetMargin f16default = new WidgetMargin(0, 0, 0, 0);

    public static final class b implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new WidgetMargin(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new WidgetMargin[i2];
        }
    }

    public WidgetMargin(int i2, int i3, int i4, int i5) {
        this.top = i2;
        this.end = i3;
        this.bottom = i4;
        this.start = i5;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getBottom() {
        return this.bottom;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getEnd() {
        return this.end;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getStart() {
        return this.start;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WidgetMargin)) {
            return false;
        }
        WidgetMargin widgetMargin = (WidgetMargin) obj;
        return this.top == widgetMargin.top && this.end == widgetMargin.end && this.bottom == widgetMargin.bottom && this.start == widgetMargin.start;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getTop() {
        return this.top;
    }

    public final int hashCode() {
        return Integer.hashCode(this.start) + l.b(this.bottom, l.b(this.end, Integer.hashCode(this.top) * 31, 31), 31);
    }

    public final String toString() {
        return androidx.compose.ui.unit.a.h(this.bottom, this.start, ", start=", ")", w.u("WidgetMargin(top=", ", end=", this.top, this.end, ", bottom="));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeInt(this.top);
        parcel.writeInt(this.end);
        parcel.writeInt(this.bottom);
        parcel.writeInt(this.start);
    }

    /* JADX INFO: renamed from: in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.WidgetMargin$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(int i2) {
            this();
        }

        private Companion() {
        }
    }
}
