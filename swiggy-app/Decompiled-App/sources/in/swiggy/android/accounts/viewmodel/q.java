package in.swiggy.android.accounts.viewmodel;

import android.text.Spanned;
import com.swiggy.platform.shared.marketplace.v1.BusinessLine;
import in.swiggy.dls.componentkit.orderitemcard.models.CardActionButtonType;
import j$.util.DesugarTimeZone;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class q extends in.swiggy.android.base.h {
    public final double A;
    public final long B;
    public final Spanned C;
    public final boolean D;
    public final boolean E;
    public final boolean F;
    public final Function0 G;
    public final Function0 H;
    public final Function0 I;
    public final String J;
    public final String K;
    public final int L;
    public final in.swiggy.android.tejas.feature.order.history.model.f M;
    public final List N;
    public final Function0 O;
    public final in.swiggy.android.tejas.oldapi.network.responses.orderhistory.i P;
    public final String Q;
    public final in.swiggy.android.tejas.oldapi.models.order.f R;
    public String S;
    public boolean T;
    public Integer U;
    public final boolean V;
    public final boolean v;
    public final String w;
    public final String x;
    public final String y;
    public final String z;

    public q(String str, String str2, String str3, String str4, double d2, long j2, Spanned spanned, boolean z, boolean z2, boolean z3, Function0 function0, Function0 function1, Function0 function2, String str5, String str6, int i2, in.swiggy.android.tejas.feature.order.history.model.f fVar, List list, Function0 function3, in.swiggy.android.tejas.oldapi.network.responses.orderhistory.i iVar, String str7, in.swiggy.android.tejas.oldapi.models.order.f fVar2, int i3) {
        String str8 = (i3 & 4) != 0 ? null : str2;
        String str9 = (i3 & 16384) != 0 ? null : str5;
        String str10 = (32768 & i3) != 0 ? null : str6;
        boolean z4 = false;
        int i4 = (65536 & i3) != 0 ? 0 : i2;
        in.swiggy.android.tejas.feature.order.history.model.f fVar3 = (131072 & i3) != 0 ? null : fVar;
        List list2 = (262144 & i3) != 0 ? EmptyList.f87280a : list;
        Function0 oVar = (524288 & i3) != 0 ? new in.swiggy.android.accounts.servicelines.o(6) : function3;
        in.swiggy.android.tejas.oldapi.network.responses.orderhistory.i iVar2 = (1048576 & i3) != 0 ? null : iVar;
        String str11 = (2097152 & i3) != 0 ? null : str7;
        in.swiggy.android.tejas.oldapi.models.order.f fVar4 = (i3 & 8388608) == 0 ? fVar2 : null;
        list2.getClass();
        this.v = true;
        this.w = str;
        this.x = str8;
        this.y = str3;
        this.z = str4;
        this.A = d2;
        this.B = j2;
        this.C = spanned;
        this.D = z;
        this.E = z2;
        this.F = z3;
        this.G = function0;
        this.H = function1;
        this.I = function2;
        this.J = str9;
        this.K = str10;
        this.L = i4;
        this.M = fVar3;
        this.N = list2;
        this.O = oVar;
        this.P = iVar2;
        this.Q = str11;
        this.R = fVar4;
        if (kotlin.text.x.q(str9, "created", true) && iVar2 != null && Intrinsics.e(str11, in.swiggy.android.tejas.extensions.a.b(BusinessLine.BUSINESS_LINE_INSTAMART.INSTANCE))) {
            z4 = true;
        }
        this.V = z4;
    }

    public final String h4() {
        String str;
        String strJ;
        String strD;
        int i2 = this.L;
        if ((i2 == 3 || i2 == 1) && (str = this.K) != null) {
            return defpackage.w.k("₹", str);
        }
        double d2 = this.A;
        in.swiggy.android.tejas.feature.order.history.model.f fVar = this.M;
        if (fVar != null) {
            return (fVar == null || (strD = fVar.d()) == null) ? in.swiggy.android.dish.dishviewmodels.s.w(d2) : strD;
        }
        in.swiggy.android.tejas.oldapi.models.order.f fVar2 = this.R;
        if (fVar2 != null) {
            return (fVar2 == null || (strJ = fVar2.j()) == null) ? in.swiggy.android.dish.dishviewmodels.s.w(d2) : strJ;
        }
        return in.swiggy.android.dish.dishviewmodels.s.w(d2);
    }

    public final in.swiggy.android.commons.utils.imageutil.BusinessLine i4() {
        String strB = in.swiggy.android.tejas.extensions.a.b(BusinessLine.BUSINESS_LINE_INSTAMART.INSTANCE);
        String str = this.Q;
        if (Intrinsics.e(str, strB)) {
            return in.swiggy.android.commons.utils.imageutil.BusinessLine.Instamart;
        }
        return Intrinsics.e(str, in.swiggy.android.tejas.extensions.a.b(BusinessLine.BUSINESS_LINE_DINEOUT.INSTANCE)) ? in.swiggy.android.commons.utils.imageutil.BusinessLine.Dineout : in.swiggy.android.commons.utils.imageutil.BusinessLine.Food;
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        String str = this.J;
        if (str != null) {
            if (str.equalsIgnoreCase("SCHEDULED")) {
                this.T = true;
                this.U = Integer.valueOf(in.swiggy.android.accounts.d.ic_scheduled);
                this.S = Y3().getString(in.swiggy.android.accounts.h.scheduled_text);
            } else {
                this.T = false;
            }
        }
        List list = this.N;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof in.swiggy.android.tejas.oldapi.network.responses.orderhistory.h.b) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            in.swiggy.android.accounts.utils.e.b((in.swiggy.android.tejas.oldapi.network.responses.orderhistory.h.b) it.next(), Y3(), null);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            if (obj2 instanceof in.swiggy.android.tejas.oldapi.network.responses.orderhistory.h.c) {
                arrayList2.add(obj2);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            in.swiggy.android.accounts.utils.e.c((in.swiggy.android.tejas.oldapi.network.responses.orderhistory.h.c) it2.next(), Y3(), null);
        }
    }

    public final ArrayList j4(int i2) {
        ArrayList arrayList = new ArrayList();
        int i3 = i2 - 1;
        for (int i4 = 0; i4 < i3; i4++) {
            arrayList.add(EmptyList.f87280a);
        }
        ArrayList arrayList2 = new ArrayList();
        if (!this.D) {
            arrayList2.add(new in.swiggy.dls.componentkit.orderitemcard.models.b(f4().getString(in.swiggy.android.accounts.h.help), null, false, CardActionButtonType.SECONDARY, false, this.I, null, 174));
        }
        if (!this.V) {
            if (arrayList2.size() > 0) {
                arrayList2.add(new in.swiggy.dls.componentkit.orderitemcard.models.d(12.0f));
            }
            arrayList2.add(new in.swiggy.dls.componentkit.orderitemcard.models.b(f4().getString(in.swiggy.android.accounts.h.track_order_lable), null, false, CardActionButtonType.PRIMARY, false, this.H, null, 174));
        }
        arrayList.add(arrayList2);
        return arrayList;
    }

    public final String k4() {
        String strValueOf;
        String strValueOf2;
        in.swiggy.android.tejas.feature.order.history.model.f fVar = this.M;
        if ((fVar != null ? fVar.c() : null) != null) {
            String strC = fVar.c();
            return strC == null ? "" : strC;
        }
        in.swiggy.android.tejas.oldapi.models.order.f fVar2 = this.R;
        if ((fVar2 != null ? fVar2.d() : null) != null) {
            return fVar2.d();
        }
        try {
            String[] strArr = {"January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"};
            Date date = new Date(this.B * 1000);
            new SimpleDateFormat("dd/MM/yyyy HH:MM:ss").setTimeZone(DesugarTimeZone.getTimeZone(in.swiggy.android.tejas.utils.d.TIME_ZONE_ASIA_KOLKATA));
            int month = date.getMonth();
            int date2 = date.getDate();
            int hours = date.getHours();
            int minutes = date.getMinutes();
            if (hours >= 13) {
                int i2 = hours - 12;
                if (i2 < 10) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(i2);
                    strValueOf = sb.toString();
                } else {
                    strValueOf = String.valueOf(i2);
                }
            } else if (hours < 10) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(hours);
                strValueOf = sb2.toString();
            } else {
                strValueOf = String.valueOf(hours);
            }
            if (minutes < 10) {
                strValueOf2 = "0" + minutes;
            } else {
                strValueOf2 = String.valueOf(minutes);
            }
            String str = strValueOf + ":" + strValueOf2 + (hours < 12 ? " AM" : " PM");
            return strArr[month] + " " + date2 + ", " + str;
        } catch (NumberFormatException e2) {
            in.swiggy.android.commons.utils.w.l("AccountScreenUtil", e2);
            return "";
        }
    }
}
