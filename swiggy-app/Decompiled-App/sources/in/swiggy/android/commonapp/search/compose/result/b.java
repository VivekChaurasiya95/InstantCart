package in.swiggy.android.commonapp.search.compose.result;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.compose.ui.graphics.w0;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31464a = 0;
    public final /* synthetic */ float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f31465c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f31466d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f31467e;

    public /* synthetic */ b(com.airbnb.lottie.j jVar, Context context, d dVar, float f2) {
        this.f31465c = jVar;
        this.f31466d = context;
        this.f31467e = dVar;
        this.b = f2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object obj2;
        Object eVar;
        in.swiggy.android.commonsui.bindingadapters.e0 e0Var;
        com.airbnb.lottie.y yVar;
        int i2;
        int i3;
        HashMap map;
        Map map2;
        int i4 = this.f31464a;
        Object obj3 = this.f31467e;
        Object obj4 = this.f31466d;
        Object obj5 = this.f31465c;
        boolean z = true;
        switch (i4) {
            case 0:
                com.airbnb.lottie.j jVar = (com.airbnb.lottie.j) obj5;
                Context context = (Context) obj4;
                d dVar = (d) obj3;
                ((androidx.compose.runtime.d0) obj).getClass();
                if (jVar != null) {
                    Map map3 = dVar.f31478d;
                    BusinessLine businessLine = BusinessLine.Food;
                    in.swiggy.android.commonsui.utils.dls.j jVar2 = dVar.f31479e;
                    in.swiggy.android.searchresults.aisearchloader.b bVar = new in.swiggy.android.searchresults.aisearchloader.b(0);
                    context.getClass();
                    map3.getClass();
                    businessLine.getClass();
                    jVar2.getClass();
                    if (map3.isEmpty()) {
                        eVar = new in.swiggy.android.searchresults.aisearchloader.b(1);
                    } else {
                        Map mapC = jVar.c();
                        Set setKeySet = map3.keySet();
                        mapC.getClass();
                        HashMap map4 = (HashMap) mapC;
                        LinkedHashMap linkedHashMap = new LinkedHashMap(kotlin.collections.o0.a(map4.size()));
                        for (Map.Entry entry : map4.entrySet()) {
                            linkedHashMap.put(entry.getKey(), ((com.airbnb.lottie.y) entry.getValue()).f14610f);
                        }
                        for (Map.Entry entry2 : in.swiggy.android.searchresults.aisearchloader.a.a(setKeySet, linkedHashMap).entrySet()) {
                            ((com.airbnb.lottie.y) kotlin.collections.p0.d(mapC, (String) entry2.getKey())).f14610f = (Bitmap) entry2.getValue();
                        }
                        ArrayList arrayList = new ArrayList();
                        Iterator it = map3.entrySet().iterator();
                        while (it.hasNext()) {
                            Map.Entry entry3 = (Map.Entry) it.next();
                            String str = (String) entry3.getKey();
                            in.swiggy.android.commonsui.bindingadapters.e0 e0Var2 = (in.swiggy.android.commonsui.bindingadapters.e0) entry3.getValue();
                            com.airbnb.lottie.y yVar2 = (com.airbnb.lottie.y) map4.get(str);
                            if (yVar2 == null) {
                                map2 = mapC;
                                it = it;
                                map = map4;
                            } else {
                                int i5 = yVar2.b;
                                int i6 = yVar2.f14606a;
                                String strB = e0Var2.f32172a;
                                Map map5 = mapC;
                                if (kotlin.text.x.x(strB, "https://", z) || kotlin.text.x.x(strB, "http://", z)) {
                                    e0Var = e0Var2;
                                    yVar = yVar2;
                                    i2 = i5;
                                    i3 = i6;
                                } else {
                                    e0Var = e0Var2;
                                    i2 = i5;
                                    yVar = yVar2;
                                    i3 = i6;
                                    strB = in.swiggy.android.commonsui.utils.dls.j.a(jVar2, businessLine, Integer.valueOf(i6), Integer.valueOf(i5), false, false, 1010).b(i2, i3, strB);
                                }
                                String str2 = strB;
                                map = map4;
                                com.airbnb.lottie.y yVar3 = yVar;
                                in.swiggy.android.searchresults.aisearchloader.c cVar = new in.swiggy.android.searchresults.aisearchloader.c(yVar3, e0Var, this.b, map5, str, bVar, str2, yVar.f14606a, yVar.b);
                                map2 = map5;
                                arrayList.add(cVar);
                                in.swiggy.android.commonsui.glide.d dVarP0 = ((in.swiggy.android.commonsui.glide.d) ((in.swiggy.android.commonsui.glide.e) com.bumptech.glide.c.b(context).f(context)).y().Y(str2)).m0(i3, i2).p0(new com.bumptech.glide.load.engine.d(in.swiggy.android.searchresults.aisearchloader.h.f63943a));
                                dVarP0.Q(cVar, null, dVarP0, com.bumptech.glide.util.f.f15609a);
                            }
                            map4 = map;
                            mapC = map2;
                            it = it;
                            z = true;
                        }
                        eVar = new in.swiggy.android.payment.utility.placeorder.e(10, arrayList, context);
                    }
                    obj2 = eVar;
                } else {
                    obj2 = null;
                }
                return new androidx.activity.compose.e(obj2, 8);
            default:
                in.swiggy.android.compose.search.screen.d dVar2 = (in.swiggy.android.compose.search.screen.d) obj3;
                w0 w0Var = (w0) obj;
                w0Var.getClass();
                w0Var.G(Float.intBitsToFloat((int) (w0Var.r & 4294967295L)) * ((Number) ((in.swiggy.android.compose.search.screen.f) obj5).f37319c.d()).floatValue());
                w0Var.x(w0Var.s.l0() * this.b);
                w0Var.y((androidx.compose.foundation.shape.f) obj4);
                w0Var.d(true);
                w0Var.c(dVar2.f37298d);
                w0Var.C(dVar2.f37299e);
                return Unit.f87273a;
        }
    }

    public /* synthetic */ b(in.swiggy.android.compose.search.screen.f fVar, float f2, androidx.compose.foundation.shape.f fVar2, in.swiggy.android.compose.search.screen.d dVar) {
        this.f31465c = fVar;
        this.b = f2;
        this.f31466d = fVar2;
        this.f31467e = dVar;
    }
}
