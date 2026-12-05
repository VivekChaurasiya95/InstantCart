package in.swiggy.android.commonsui.view;

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes4.dex */
public class ExpirationTimerView extends AppCompatTextView {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f32720k = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public b f32721h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.wibmo.threeds2.sdk.ui.g f32722i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f32723j;

    public /* synthetic */ ExpirationTimerView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    private final void setTimeLeftText(long j2) {
        String str;
        String str2;
        long j3 = j2 / 3600000;
        long j4 = (j2 / 60000) % 60;
        long j5 = (j2 / 1000) % 60;
        long j6 = j2 / 86400000;
        if (!this.f32723j) {
            int i2 = (int) j6;
            if (i2 == 1) {
                str = j6 + " Day";
            } else if (i2 > 1) {
                str = j6 + " Days";
            } else {
                str = String.format("%02d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j3), Long.valueOf(j4), Long.valueOf(j5)}, 3));
            }
            setText(str);
            return;
        }
        int i3 = (int) j6;
        if (i3 == 1) {
            str2 = j6 + " Day";
        } else if (i3 > 1) {
            str2 = j6 + " Days";
        } else {
            int i4 = (int) j3;
            if (i4 == 1) {
                str2 = j3 + " Hour";
            } else if (i4 > 1) {
                str2 = j3 + " Hours";
            } else {
                str2 = String.format("%02d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j3), Long.valueOf(j4), Long.valueOf(j5)}, 3));
            }
        }
        setText(str2);
    }

    public final long getCountDownInterval() {
        return 1000L;
    }

    public final void q(long j2) {
        setTimeLeftText(j2);
    }

    public final void setExpiresIn(long j2) {
        com.wibmo.threeds2.sdk.ui.g gVar = this.f32722i;
        if (gVar != null) {
            gVar.cancel();
        }
        com.wibmo.threeds2.sdk.ui.g gVar2 = new com.wibmo.threeds2.sdk.ui.g(j2, this, getCountDownInterval());
        this.f32722i = gVar2;
        gVar2.start();
    }

    public final void setOnExpireListener(b bVar) {
        this.f32721h = bVar;
    }

    public final void setOnTickListener(c cVar) {
    }

    public final void setShowTimerOnlyInLastHour(Boolean bool) {
        if (bool != null) {
            this.f32723j = bool.booleanValue();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExpirationTimerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExpirationTimerView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExpirationTimerView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }
}
