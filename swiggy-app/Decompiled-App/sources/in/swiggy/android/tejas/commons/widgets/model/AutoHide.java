package in.swiggy.android.tejas.commons.widgets.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lin/swiggy/android/tejas/commons/widgets/model/AutoHide;", "", "hide", "", "duration", "", "<init>", "(ZI)V", "getHide", "()Z", "getDuration", "()I", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class AutoHide {
    private final int duration;
    private final boolean hide;

    public /* synthetic */ AutoHide(boolean z, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? false : z, i2);
    }

    public static /* synthetic */ AutoHide copy$default(AutoHide autoHide, boolean z, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z = autoHide.hide;
        }
        if ((i3 & 2) != 0) {
            i2 = autoHide.duration;
        }
        return autoHide.copy(z, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getHide() {
        return this.hide;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getDuration() {
        return this.duration;
    }

    @NotNull
    public final AutoHide copy(boolean hide, int duration) {
        return new AutoHide(hide, duration);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AutoHide)) {
            return false;
        }
        AutoHide autoHide = (AutoHide) other;
        return this.hide == autoHide.hide && this.duration == autoHide.duration;
    }

    public final int getDuration() {
        return this.duration;
    }

    public final boolean getHide() {
        return this.hide;
    }

    public int hashCode() {
        return Integer.hashCode(this.duration) + (Boolean.hashCode(this.hide) * 31);
    }

    @NotNull
    public String toString() {
        return "AutoHide(hide=" + this.hide + ", duration=" + this.duration + ")";
    }

    public AutoHide(boolean z, int i2) {
        this.hide = z;
        this.duration = i2;
    }
}
