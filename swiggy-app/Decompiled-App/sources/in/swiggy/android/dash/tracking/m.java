package in.swiggy.android.dash.tracking;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.widget.rxcards.viewmodels.rig.r;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import org.json.JSONException;

/* JADX INFO: loaded from: classes3.dex */
public final class m extends org.slf4j.helpers.g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f41294e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f41295f;

    public /* synthetic */ m(Object obj, int i2) {
        this.f41294e = i2;
        this.f41295f = obj;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // org.slf4j.helpers.g
    public void Z(int i2, int i3, int i4, int i5, int i6) throws JSONException {
        String value;
        Integer position;
        int i7 = this.f41294e;
        iIntValue = 0;
        int iIntValue = 0;
        Object obj = this.f41295f;
        switch (i7) {
            case 0:
                n nVar = (n) obj;
                nVar.X = i3;
                nVar.Y = i5;
                nVar.O.onNext(Boolean.TRUE);
                break;
            case 1:
                in.swiggy.android.dash.tracking.cards.viewmodels.j jVar = (in.swiggy.android.dash.tracking.cards.viewmodels.j) obj;
                jVar.s = i3;
                jVar.t = i4;
                jVar.u = i5;
                jVar.v = i6;
                jVar.r = i2 > 0;
                jVar.p.onNext(Boolean.TRUE);
                break;
            case 2:
                ((in.swiggy.android.docombinedinventory.viewmodels.a) obj).Q.f(Boolean.valueOf(i4 > 0 || i3 > 0));
                break;
            case 3:
                in.swiggy.android.restaurantlistingpage.i iVar = (in.swiggy.android.restaurantlistingpage.i) obj;
                if (i4 > 0) {
                    iVar.q4();
                } else {
                    iVar.U.f(iVar.f4().s(in.swiggy.android.commonsui.ui.g.dimen_0dp));
                }
                break;
            case 5:
                r rVar = (r) obj;
                ArrayList arrayList = rVar.E;
                if (!rVar.N && i6 == arrayList.size() - 1 && arrayList.size() > 1) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : arrayList) {
                        if (obj2 instanceof in.swiggy.swiggy.mxn_kit.interfaces.a) {
                            arrayList2.add(obj2);
                        }
                    }
                    in.swiggy.swiggy.mxn_kit.interfaces.a aVar = (in.swiggy.swiggy.mxn_kit.interfaces.a) CollectionsKt.d0(arrayList2);
                    String strD = aVar != null ? aVar.d("direct") : null;
                    LinkedHashMap linkedHashMapS = p0.s((Map) rVar.P.getF87262a());
                    ListingMenuItem listingMenuItem = (ListingMenuItem) CollectionsKt.d0(rVar.f78101a.getData().getMenuItems());
                    if (listingMenuItem != null && com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) rVar.f78107h.q).a())) {
                        in.swiggy.android.feature.egregiouscart.d.k0(linkedHashMapS, listingMenuItem.getMenuItem().priceComparisonComms);
                    }
                    in.swiggy.android.analytics.interfaces.a aVar2 = rVar.p;
                    AnalyticsData analyticsDataL = rVar.l();
                    String screenName = analyticsDataL != null ? analyticsDataL.getScreenName() : null;
                    AnalyticsData analyticsDataL2 = rVar.l();
                    if (analyticsDataL2 == null || (value = analyticsDataL2.getValue()) == null) {
                        value = "";
                    }
                    String str = value;
                    AnalyticsData analyticsDataL3 = rVar.l();
                    if (analyticsDataL3 != null && (position = analyticsDataL3.getPosition()) != null) {
                        iIntValue = position.intValue();
                    }
                    in.swiggy.android.analytics.gtm.c cVarS = aVar2.s(screenName, "impression-horizontal-end", str, iIntValue, strD, linkedHashMapS);
                    cVarS.getClass();
                    rVar.p.a(cVarS);
                    rVar.N = true;
                    break;
                }
                break;
        }
    }

    @Override // org.slf4j.helpers.g
    public void a0(RecyclerView recyclerView, int i2, int i3, int i4, int i5, int i6, int i7) {
        switch (this.f41294e) {
            case 4:
                in.swiggy.android.widget.rxcards.viewmodels.rdg.j jVar = (in.swiggy.android.widget.rxcards.viewmodels.rdg.j) this.f41295f;
                ArrayList arrayList = jVar.C;
                if (com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) jVar.f78041l).a())) {
                    Context context = recyclerView.getContext();
                    context.getClass();
                    in.swiggy.android.mxn.toing.a.b(context);
                }
                if (!jVar.H && i6 <= arrayList.size() - 1 && arrayList.size() > 1 && i4 <= i6) {
                    while (true) {
                        jVar.m(i4, jVar.f78034e, String.valueOf(arrayList.size()));
                        if (i4 != i6) {
                            i4++;
                        }
                    }
                }
                if (i7 == arrayList.size() - 1 && arrayList.size() > 1) {
                    jVar.H = true;
                    break;
                }
                break;
            default:
                super.a0(recyclerView, i2, i3, i4, i5, i6, i7);
                break;
        }
    }
}
