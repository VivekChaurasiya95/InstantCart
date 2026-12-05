package in.swiggy.dls.componentkit.searchbar.hint;

import android.os.Handler;
import android.os.Looper;
import androidx.camera.camera2.internal.l;
import com.swiggy.assure.v1.x0;
import com.swiggy.gandalf.widgets.v2.h;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f82015a;
    public final a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextStyleV2 f82016c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextColor f82017d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f82018e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f82019f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Handler f82020g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Function2 f82021h;

    public /* synthetic */ b(boolean z, a aVar, TextStyleV2 textStyleV2, TextColor textColor, long j2, long j3, int i2) {
        this((i2 & 1) != 0 ? false : z, aVar, (i2 & 4) != 0 ? TextStyleV2.BODY1_NEUTRAL_REGULAR : textStyleV2, (i2 & 8) != 0 ? TextColor.TEXT_COLOR_LOW_EMPHASIS : textColor, (i2 & 16) != 0 ? 2000L : j2, (i2 & 32) != 0 ? 2000L : j3, new Handler(Looper.getMainLooper()), null);
    }

    public static b b(b bVar, a aVar, TextStyleV2 textStyleV2, int i2) {
        boolean z = bVar.f82015a;
        if ((i2 & 2) != 0) {
            aVar = bVar.b;
        }
        a aVar2 = aVar;
        if ((i2 & 4) != 0) {
            textStyleV2 = bVar.f82016c;
        }
        TextStyleV2 textStyleV3 = textStyleV2;
        TextColor textColor = bVar.f82017d;
        long j2 = bVar.f82018e;
        long j3 = bVar.f82019f;
        Handler handler = bVar.f82020g;
        Function2 function2 = bVar.f82021h;
        bVar.getClass();
        aVar2.getClass();
        textStyleV3.getClass();
        textColor.getClass();
        handler.getClass();
        return new b(z, aVar2, textStyleV3, textColor, j2, j3, handler, function2);
    }

    public final void a() {
        this.f82020g.removeCallbacksAndMessages(null);
        this.f82021h = null;
    }

    public final Handler c() {
        return this.f82020g;
    }

    public final long d() {
        return this.f82019f;
    }

    public final a e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f82015a == bVar.f82015a && Intrinsics.e(this.b, bVar.b) && this.f82016c == bVar.f82016c && this.f82017d == bVar.f82017d && this.f82018e == bVar.f82018e && this.f82019f == bVar.f82019f && Intrinsics.e(this.f82020g, bVar.f82020g) && Intrinsics.e(this.f82021h, bVar.f82021h);
    }

    public final long f() {
        return this.f82018e;
    }

    public final TextColor g() {
        return this.f82017d;
    }

    public final TextStyleV2 h() {
        return this.f82016c;
    }

    public final int hashCode() {
        int iHashCode = (this.f82020g.hashCode() + l.c(l.c(x0.c(this.f82017d, h.b(this.f82016c, (this.b.hashCode() + (Boolean.hashCode(this.f82015a) * 31)) * 31, 31), 31), 31, this.f82018e), 31, this.f82019f)) * 31;
        Function2 function2 = this.f82021h;
        return iHashCode + (function2 == null ? 0 : function2.hashCode());
    }

    public final boolean i() {
        return this.f82015a;
    }

    public final void j(in.swiggy.android.widget.restaurant.collection.header.compose.a aVar) {
        this.f82021h = aVar;
    }

    public final String toString() {
        Function2 function2 = this.f82021h;
        StringBuilder sb = new StringBuilder("SearchQueryHintDataModel(isDynamicPlaceholderEnabled=");
        sb.append(this.f82015a);
        sb.append(", placeholderData=");
        sb.append(this.b);
        sb.append(", textStyle=");
        j4.s(this.f82017d, this.f82016c, ", textColor=", ", startDelay=", sb);
        sb.append(this.f82018e);
        l.C(this.f82019f, ", animationInterval=", ", animationHandler=", sb);
        sb.append(this.f82020g);
        sb.append(", animationUpdateListener=");
        sb.append(function2);
        sb.append(")");
        return sb.toString();
    }

    public b(boolean z, a aVar, TextStyleV2 textStyleV2, TextColor textColor, long j2, long j3, Handler handler, Function2 function2) {
        textStyleV2.getClass();
        textColor.getClass();
        this.f82015a = z;
        this.b = aVar;
        this.f82016c = textStyleV2;
        this.f82017d = textColor;
        this.f82018e = j2;
        this.f82019f = j3;
        this.f82020g = handler;
        this.f82021h = function2;
    }
}
