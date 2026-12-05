package in.swiggy.android.composer.feature.egregiouscart.data;

import androidx.appcompat.widget.a1;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.tejas.commons.oldapi.models.track.cards.carddata.LottieRepeatMode;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37887a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f37888c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f37889d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Integer f37890e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LottieRepeatMode f37891f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Function1 f37892g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function0 f37893h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Function0 f37894i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Function0 f37895j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Function0 f37896k;

    public a(String str, List list, String str2, String str3, Integer num, LottieRepeatMode lottieRepeatMode, Function1 function1, Function0 function0, Function0 function2, Function0 function3, Function0 function4) {
        this.f37887a = str;
        this.b = list;
        this.f37888c = str2;
        this.f37889d = str3;
        this.f37890e = num;
        this.f37891f = lottieRepeatMode;
        this.f37892g = function1;
        this.f37893h = function0;
        this.f37894i = function2;
        this.f37895j = function3;
        this.f37896k = function4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f37887a, aVar.f37887a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f37888c, aVar.f37888c) && Intrinsics.e(this.f37889d, aVar.f37889d) && Intrinsics.e(this.f37890e, aVar.f37890e) && this.f37891f == aVar.f37891f && Intrinsics.e(this.f37892g, aVar.f37892g) && Intrinsics.e(this.f37893h, aVar.f37893h) && Intrinsics.e(this.f37894i, aVar.f37894i) && Intrinsics.e(this.f37895j, aVar.f37895j) && Intrinsics.e(this.f37896k, aVar.f37896k);
    }

    public final int hashCode() {
        String str = this.f37887a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List list = this.b;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.f37888c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f37889d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.f37890e;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        LottieRepeatMode lottieRepeatMode = this.f37891f;
        int iHashCode6 = (iHashCode5 + (lottieRepeatMode == null ? 0 : lottieRepeatMode.hashCode())) * 31;
        Function1 function1 = this.f37892g;
        int iHashCode7 = (iHashCode6 + (function1 == null ? 0 : function1.hashCode())) * 31;
        Function0 function0 = this.f37893h;
        int iHashCode8 = (iHashCode7 + (function0 == null ? 0 : function0.hashCode())) * 31;
        Function0 function2 = this.f37894i;
        int iHashCode9 = (iHashCode8 + (function2 == null ? 0 : function2.hashCode())) * 31;
        Function0 function3 = this.f37895j;
        int iHashCode10 = (iHashCode9 + (function3 == null ? 0 : function3.hashCode())) * 31;
        Function0 function4 = this.f37896k;
        return iHashCode10 + (function4 != null ? function4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbQ = a1.q("EgregiousCartUiState(title=", this.f37887a, ", buttonInfo=", this.b, ", snoozeMessage=");
        androidx.compose.ui.unit.a.z(sbQ, this.f37888c, ", lottieUrl=", this.f37889d, ", lottieRepeatCount=");
        sbQ.append(this.f37890e);
        sbQ.append(", lottieRepeatMode=");
        sbQ.append(this.f37891f);
        sbQ.append(", onCheckBoxClicked=");
        sbQ.append(this.f37892g);
        sbQ.append(", onBackgroundClick=");
        sbQ.append(this.f37893h);
        sbQ.append(", onDismiss=");
        x0.C(sbQ, this.f37894i, ", onCtaTypeCart=", this.f37895j, ", onCtaTypeMenu=");
        return x0.o(sbQ, this.f37896k, ")");
    }
}
