package in.swiggy.android.tejas.commons.feature.dineout.widgets.model;

import com.airbnb.lottie.compose.a;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/PopUpClickEvent;", "", "onButtonClickEvent", "", "<init>", "(Z)V", "getOnButtonClickEvent", "()Z", "component1", "copy", "equals", "other", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class PopUpClickEvent {
    private final boolean onButtonClickEvent;

    public /* synthetic */ PopUpClickEvent(boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z);
    }

    public static /* synthetic */ PopUpClickEvent copy$default(PopUpClickEvent popUpClickEvent, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = popUpClickEvent.onButtonClickEvent;
        }
        return popUpClickEvent.copy(z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getOnButtonClickEvent() {
        return this.onButtonClickEvent;
    }

    @NotNull
    public final PopUpClickEvent copy(boolean onButtonClickEvent) {
        return new PopUpClickEvent(onButtonClickEvent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PopUpClickEvent) && this.onButtonClickEvent == ((PopUpClickEvent) other).onButtonClickEvent;
    }

    public final boolean getOnButtonClickEvent() {
        return this.onButtonClickEvent;
    }

    public int hashCode() {
        return Boolean.hashCode(this.onButtonClickEvent);
    }

    @NotNull
    public String toString() {
        return a.o("PopUpClickEvent(onButtonClickEvent=", ")", this.onButtonClickEvent);
    }

    public PopUpClickEvent(boolean z) {
        this.onButtonClickEvent = z;
    }

    public PopUpClickEvent() {
        this(false, 1, null);
    }
}
