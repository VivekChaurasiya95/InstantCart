package androidx.activity.compose;

import android.view.View;
import androidx.compose.runtime.h1;
import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.compose.LifecycleStartStopEffectScope;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.menucommons.datamodel.d0;
import in.swiggy.android.repositories.cart.services.MroCartService;
import in.swiggy.android.repositories.cart.services.MroScopeMetadata;
import in.swiggy.android.searchresults.o0;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.PopupInfo;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.oldapi.models.listing.cards.CTAData;
import in.swiggy.android.widget.compose.kit.c2;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f136a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f137c;

    public /* synthetic */ h(Object obj, boolean z, int i2) {
        this.f136a = i2;
        this.f137c = obj;
        this.b = z;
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
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        c2 c2Var;
        int i2 = this.f136a;
        boolean z = this.b;
        Object obj2 = this.f137c;
        switch (i2) {
            case 0:
                n nVar = (n) obj2;
                nVar.f151a.setEnabled(z);
                nVar.b.g(z);
                return new k((LifecycleStartStopEffectScope) obj, nVar);
            case 1:
                String str = (String) obj2;
                androidx.sqlite.a aVar = (androidx.sqlite.a) obj;
                aVar.getClass();
                androidx.sqlite.c cVarU1 = aVar.u1("UPDATE capped_data SET isDiscarded=?, isSynced=? WHERE widgetId = ?");
                try {
                    cVarU1.b(1, z ? 1L : 0L);
                    cVarU1.b(2, 1L);
                    cVarU1.y(3, str);
                    cVarU1.s1();
                    return Unit.f87273a;
                } finally {
                    cVarU1.close();
                }
            case 2:
                in.swiggy.android.mxn.feature.home.offer.d dVar = (in.swiggy.android.mxn.feature.home.offer.d) obj2;
                long j2 = dVar.U;
                ObservableField observableField = dVar.X;
                long j3 = j2 - 1;
                dVar.U = j3;
                if (j3 <= 0) {
                    LambdaSubscriber lambdaSubscriber = dVar.p0;
                    if (lambdaSubscriber != null) {
                        SubscriptionHelper.cancel(lambdaSubscriber);
                    }
                    in.swiggy.android.tejas.feature.menu.offer.model.b bVar = dVar.I;
                    if (z) {
                        observableField.f(dVar.R0().getString(in.swiggy.android.mxn.n.new_expired_string));
                        in.swiggy.android.mxn.feature.home.offer.f fVar = dVar.C;
                        if (fVar != null) {
                            String strL = bVar.l();
                            String strP = bVar.p();
                            in.swiggy.android.menupage.provider.e eVar = (in.swiggy.android.menupage.provider.e) fVar;
                            strL.getClass();
                            strP.getClass();
                            Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                            in.swiggy.android.menu.impl.a aVar2 = eVar.f56525j;
                            in.swiggy.android.menupage.provider.a aVar3 = new in.swiggy.android.menupage.provider.a(ref$BooleanRef, 0);
                            MutableLiveData mutableLiveData = aVar2.f56022a;
                            mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.menucommons.datamodel.g(aVar3)));
                            Ref$BooleanRef ref$BooleanRef2 = new Ref$BooleanRef();
                            mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.menucommons.datamodel.f(new in.swiggy.android.menupage.provider.a(ref$BooleanRef2, 1))));
                            Ref$BooleanRef ref$BooleanRef3 = new Ref$BooleanRef();
                            mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(new d0(new in.swiggy.android.menupage.provider.a(ref$BooleanRef3, 2))));
                            if (!ref$BooleanRef.f87424a || ref$BooleanRef2.f87424a || ref$BooleanRef3.f87424a) {
                                eVar.c0 = true;
                            } else {
                                eVar.e0(new PopupInfo(eVar.m().getString(in.swiggy.android.menupage.k.deals_expired_msg), null, null, new CTA(null, null, CTAData.TYPE_REFRESH_MENU_AND_RESET_OFFER_EXPIRY, null, null, null, null, null, null, null, null, null, 4091, null), 6, null));
                            }
                            eVar.Z = strP;
                        }
                    } else {
                        observableField.f(" | " + dVar.R0().getString(in.swiggy.android.mxn.n.expired));
                    }
                    dVar.K = true;
                } else {
                    long j4 = j3 / 3600;
                    long j5 = (j3 % 3600) / 60;
                    long j6 = j3 % 60;
                    if (!z) {
                        observableField.f(" | ".concat(String.format(dVar.R0().getString(in.swiggy.android.mxn.n.loud_offer_expiry), Arrays.copyOf(new Object[]{Long.valueOf(j4), Long.valueOf(j5), Long.valueOf(j6)}, 3))));
                    } else if (StringsKt.T(dVar.M)) {
                        observableField.f(String.format(dVar.R0().getString(in.swiggy.android.mxn.n.new_loud_offer_expiry_string), Arrays.copyOf(new Object[]{Long.valueOf(j4), Long.valueOf(j5), Long.valueOf(j6)}, 3)));
                    } else {
                        observableField.f(String.format(dVar.R0().getString(in.swiggy.android.mxn.n.cd_loud_offer_expiry_string), Arrays.copyOf(new Object[]{Long.valueOf(j4), Long.valueOf(j5), Long.valueOf(j6)}, 3)));
                    }
                    if (Intrinsics.e(dVar.H.b, Boolean.TRUE)) {
                        if (dVar.J) {
                            String string = StringsKt.u0(z ? String.format(dVar.R0().getString(in.swiggy.android.mxn.n.new_loud_offer_expiry_a11y_string), Arrays.copyOf(new Object[]{Long.valueOf(j4), Long.valueOf(j5), Long.valueOf(j6)}, 3)) : " | ".concat(String.format(dVar.R0().getString(in.swiggy.android.mxn.n.loud_offer_expiry_a11y), Arrays.copyOf(new Object[]{Long.valueOf(j4), Long.valueOf(j5), Long.valueOf(j6)}, 3)))).toString();
                            in.swiggy.android.commons.utils.contextservice.c cVar = dVar.z;
                            if (cVar == null) {
                                Intrinsics.l("contextService");
                                throw r8;
                            }
                            ((in.swiggy.android.commons.utils.contextservice.b) cVar).M(in.swiggy.android.mxn.feature.home.offer.d.class, string);
                            String string2 = dVar.R0().getString(in.swiggy.android.mxn.n.menu_stub_double_tap_a11y_string);
                            in.swiggy.android.commons.utils.contextservice.c cVar2 = dVar.z;
                            if (cVar2 == null) {
                                Intrinsics.l("contextService");
                                throw 0;
                            }
                            ((in.swiggy.android.commons.utils.contextservice.b) cVar2).M(in.swiggy.android.mxn.feature.home.offer.d.class, string2);
                        }
                        if (dVar.J) {
                            dVar.J = false;
                        }
                    }
                    w.e("GridLoudOfferViewModel", "seconds remaining: " + dVar.U);
                }
                return Unit.f87273a;
            case 3:
                return MroCartService.retainLastInteractedCartMetadata$lambda$0$0(z, (Map) obj2, (MroScopeMetadata) obj);
            case 4:
                in.swiggy.android.searchcommons.r rVar = (in.swiggy.android.searchcommons.r) obj;
                rVar.getClass();
                dagger.a aVar4 = ((o0) obj2).l2;
                if (aVar4 == null) {
                    Intrinsics.l("maxSaverStateUpdateHandler");
                    throw null;
                }
                in.swiggy.android.imCart.listeners.l lVar = (in.swiggy.android.imCart.listeners.l) aVar4.get();
                ArrayList arrayList = rVar.f63519j;
                lVar.getClass();
                in.swiggy.android.imCart.listeners.l.a(arrayList, z);
                return Unit.f87273a;
            case 5:
                ((androidx.compose.runtime.d0) obj).getClass();
                return new in.swiggy.android.widget.compose.kit.d(z, (h1) obj2, 0);
            case 6:
                List list = (List) obj2;
                int iIntValue = ((Integer) obj).intValue();
                if (z) {
                    iIntValue = in.swiggy.android.widget.grid.compose.h1.c(iIntValue, list.size());
                }
                for (in.swiggy.android.widget.grid.compose.l lVar2 : (Iterable) list.get(iIntValue)) {
                    Object objI = (lVar2 == null || (c2Var = lVar2.b) == null) ? null : c2Var.i();
                    if (objI != null) {
                        return objI;
                    }
                }
                return null;
            case 7:
                in.swiggy.android.widget.search.error.compose.c cVar3 = (in.swiggy.android.widget.search.error.compose.c) obj2;
                in.swiggy.android.widget.compose.kit.b bVar2 = (in.swiggy.android.widget.compose.kit.b) obj;
                bVar2.getClass();
                if (z && (bVar2 instanceof in.swiggy.android.widget.search.error.compose.e)) {
                    cVar3.f78122c.invoke();
                }
                return Unit.f87273a;
            case 8:
                View view = (View) obj2;
                float fFloatValue = ((Float) obj).floatValue();
                if (z) {
                    view.setScaleX(fFloatValue);
                } else {
                    view.setScaleY(fFloatValue);
                }
                return Unit.f87273a;
            default:
                StringBuilder sb = (StringBuilder) obj2;
                Byte b = (Byte) obj;
                byte bByteValue = b.byteValue();
                if (io.ktor.http.a.f86120a.contains(b) || io.ktor.http.a.f86123e.contains(b)) {
                    sb.append((char) bByteValue);
                } else if (z && bByteValue == 32) {
                    sb.append('+');
                } else {
                    sb.append(io.ktor.http.a.g(bByteValue));
                }
                return Unit.f87273a;
        }
    }

    public /* synthetic */ h(boolean z, Object obj, int i2) {
        this.f136a = i2;
        this.b = z;
        this.f137c = obj;
    }
}
