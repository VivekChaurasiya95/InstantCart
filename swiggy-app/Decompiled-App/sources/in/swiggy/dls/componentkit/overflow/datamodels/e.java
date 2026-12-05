package in.swiggy.dls.componentkit.overflow.datamodels;

import defpackage.w;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.textview.TextColor;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f81461a;
    public final OverflowSize b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function0 f81462c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function1 f81463d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function2 f81464e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextColor f81465f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextColor f81466g;

    public e(ArrayList arrayList, OverflowSize overflowSize, in.swiggy.android.widget.rxcards.explicitsignals.helper.b bVar, Function1 function1, Function2 function2, TextColor textColor, TextColor textColor2, int i2) {
        bVar = (i2 & 8) != 0 ? null : bVar;
        function2 = (i2 & 32) != 0 ? null : function2;
        textColor = (i2 & 64) != 0 ? null : textColor;
        textColor2 = (i2 & 128) != 0 ? null : textColor2;
        overflowSize.getClass();
        this.f81461a = arrayList;
        this.b = overflowSize;
        this.f81462c = bVar;
        this.f81463d = function1;
        this.f81464e = function2;
        this.f81465f = textColor;
        this.f81466g = textColor2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f81461a.equals(eVar.f81461a) && this.b == eVar.b && Intrinsics.e(this.f81462c, eVar.f81462c) && this.f81463d.equals(eVar.f81463d) && Intrinsics.e(this.f81464e, eVar.f81464e) && this.f81465f == eVar.f81465f && this.f81466g == eVar.f81466g;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + w.c(this.f81461a.hashCode() * 31, 31, true)) * 31;
        Function0 function0 = this.f81462c;
        int iB = androidx.activity.a.b((iHashCode + (function0 == null ? 0 : function0.hashCode())) * 31, 31, this.f81463d);
        Function2 function2 = this.f81464e;
        int iHashCode2 = (iB + (function2 == null ? 0 : function2.hashCode())) * 31;
        TextColor textColor = this.f81465f;
        int iHashCode3 = (iHashCode2 + (textColor == null ? 0 : textColor.hashCode())) * 31;
        TextColor textColor2 = this.f81466g;
        return iHashCode3 + (textColor2 != null ? textColor2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OverflowDataModel(actionItems=");
        sb.append(this.f81461a);
        sb.append(", showDivider=true, size=");
        sb.append(this.b);
        sb.append(", notifyDismiss=");
        sb.append(this.f81462c);
        sb.append(", actionCallBack=");
        sb.append(this.f81463d);
        sb.append(", overflowShown=");
        sb.append(this.f81464e);
        sb.append(", separatorColor=");
        sb.append(this.f81465f);
        sb.append(", backgroundColor=");
        return o6.p(sb, this.f81466g, ")");
    }
}
