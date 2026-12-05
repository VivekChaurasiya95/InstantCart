package in.swiggy.android.imOverlay.multivariant.viewmodel;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.instamart_base.items.ItemWidgetType;
import in.swiggy.android.instamart_base.product.DefaultTag;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.GradientStyle;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.CardGrid;
import in.swiggy.android.tejas.commons.listing.grid.model.ClusterThemeType;
import in.swiggy.android.tejas.commons.listing.grid.model.ContainerStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionReference;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionType;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridHeaderData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridItemOrdering;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.listing.grid.model.HeaderStyling;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetBorderStyle;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.im.feature.model.MiniMxNRequestData;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.collections.z;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes6.dex */
public final class o extends m {
    public final in.swiggy.android.imOverlay.multivariant.util.a W;
    public final ArrayList X;
    public final HashMap Y;
    public final d0 Z;
    public final e a0;
    public final ObservableBoolean b0;
    public final ObservableField c0;
    public final in.swiggy.android.viewmodelfactoryutils.error.j d0;
    public final Function0 e0;
    public in.swiggy.android.instamart_widgets.multivariant.viewmodel.g f0;
    public boolean g0;
    public final Lazy h0;
    public final Lazy i0;
    public final String j0;
    public dagger.a k0;
    public final Lazy l0;
    public final Lazy m0;
    public final Lazy n0;
    public final Lazy o0;
    public final Lazy p0;
    public final Lazy q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(in.swiggy.android.imOverlay.multivariant.util.a aVar, ArrayList arrayList, HashMap map, d0 d0Var, in.swiggy.android.analytics.newrelic.b bVar, e eVar, ObservableBoolean observableBoolean, ObservableField observableField, in.swiggy.android.viewmodelfactoryutils.error.j jVar, Function0 function0) {
        InstamartProduct item;
        super(aVar, arrayList, map, d0Var, bVar, eVar, jVar);
        aVar.getClass();
        bVar.getClass();
        eVar.getClass();
        observableBoolean.getClass();
        observableField.getClass();
        jVar.getClass();
        this.W = aVar;
        this.X = arrayList;
        this.Y = map;
        this.Z = d0Var;
        this.a0 = eVar;
        this.b0 = observableBoolean;
        this.c0 = observableField;
        this.d0 = jVar;
        this.e0 = function0;
        this.h0 = LazyKt.lazy(new n(this, 5));
        this.i0 = LazyKt.lazy(new n(this, 6));
        IMProductWithAnalytics iMProductWithAnalyticsA = aVar.a();
        this.j0 = (iMProductWithAnalyticsA == null || (item = iMProductWithAnalyticsA.getItem()) == null) ? null : item.getProductId();
        this.l0 = LazyKt.lazy(new n(this, 7));
        this.m0 = LazyKt.lazy(new j(6));
        this.n0 = LazyKt.lazy(new n(this, 8));
        this.o0 = LazyKt.lazy(new j(7));
        this.p0 = LazyKt.lazy(new n(this, 9));
        this.q0 = LazyKt.lazy(new j(5));
    }

    @Override // in.swiggy.android.imOverlay.multivariant.viewmodel.m
    public final void A() {
        d0 d0Var = this.Z;
        if (d0Var != null) {
            kotlinx.coroutines.n.w(d0Var, null, null, new MultivariantMiniMxNUseCaseV2$listenForMaxSaverUnlockUpdate$1(this, null), 3);
        }
    }

    public final void E(in.swiggy.android.tejas.commons.instamart.grid.models.a aVar) {
        AnalyticsData analyticsDataCopy$default;
        Object next;
        InstamartProduct item;
        List<Variation> variations;
        Variation variation;
        Map<String, String> extraData;
        Iterator it = aVar.getItems().iterator();
        loop0: while (true) {
            analyticsDataCopy$default = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            List<Variation> variations2 = ((IMProductWithAnalytics) next).getItem().getVariations();
            if (!(variations2 instanceof Collection) || !variations2.isEmpty()) {
                Iterator<T> it2 = variations2.iterator();
                while (it2.hasNext()) {
                    if (((Variation) it2.next()).isListingVariant()) {
                        break loop0;
                    }
                }
            }
        }
        IMProductWithAnalytics iMProductWithAnalyticsC = C((IMProductWithAnalytics) next);
        this.L = iMProductWithAnalyticsC;
        Lazy lazy = this.p0;
        if (iMProductWithAnalyticsC != null && (item = iMProductWithAnalyticsC.getItem()) != null && (variations = item.getVariations()) != null && (variation = (Variation) CollectionsKt.firstOrNull(variations)) != null) {
            c cVar = (c) lazy.getF87262a();
            String productId = iMProductWithAnalyticsC.getItem().getProductId();
            String parentProductId = iMProductWithAnalyticsC.getItem().getParentProductId();
            String spinId = variation.getSpinId();
            String name = variation.getName();
            String strF = in.swiggy.android.instamart.utils.b.f(variation);
            List<String> attributeTags = variation.getAttributeTags();
            String str = attributeTags != null ? (String) CollectionsKt.firstOrNull(attributeTags) : null;
            List<String> attributeTags2 = variation.getAttributeTags();
            String str2 = attributeTags2 != null ? (String) CollectionsKt.W(1, attributeTags2) : null;
            boolean zIsRxRequired = variation.isRxRequired();
            AnalyticsData analyticsData = iMProductWithAnalyticsC.getAnalyticsData();
            if (analyticsData != null) {
                Object obj = x().get();
                obj.getClass();
                HashMap mapE = p0.e(new Pair("storeId", String.valueOf(((in.swiggy.android.instamart.repository.k) obj).f(StoreType.PRIMARY))), new Pair("bl", "IM"), new Pair("listed_variant", "true"));
                AnalyticsData analyticsData2 = iMProductWithAnalyticsC.getAnalyticsData();
                if (analyticsData2 != null && (extraData = analyticsData2.getExtraData()) != null) {
                    mapE.putAll(extraData);
                }
                analyticsDataCopy$default = AnalyticsData.copy$default(analyticsData, null, null, null, null, null, null, null, mapE, 127, null);
            }
            cVar.S3(productId, parentProductId, spinId, name, strF, str, str2, zIsRxRequired, analyticsDataCopy$default);
        }
        this.b0.f(true);
        this.c0.f((c) lazy.getF87262a());
    }

    @Override // in.swiggy.android.imOverlay.multivariant.viewmodel.m, in.swiggy.android.instamart_overlay_kit.minimxn.b
    public final in.swiggy.android.mvvm.base.a d() {
        return (i) this.n0.getF87262a();
    }

    @Override // in.swiggy.android.imOverlay.multivariant.viewmodel.m, in.swiggy.android.instamart_overlay_kit.minimxn.b
    public final void e() {
        super.e();
        this.c0.f(null);
        this.b0.f(false);
    }

    @Override // in.swiggy.android.imOverlay.multivariant.viewmodel.m, in.swiggy.android.instamart_overlay_kit.minimxn.b
    public final int g() {
        return in.swiggy.android.imOverlay.f.multivariant_hc_shimmer_v2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.imOverlay.multivariant.viewmodel.m
    public final ArrayList l(List list, MiniMxNRequestData miniMxNRequestData, String str) {
        GridHeaderData header;
        List items;
        list.getClass();
        this.G = 0;
        if (str == null) {
            str = "";
        }
        this.I = str;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        Object[] objArr = false;
        while (true) {
            if (!it.hasNext()) {
                if (arrayList.isEmpty()) {
                    List listP = p(miniMxNRequestData != null ? miniMxNRequestData.getMultivariate() : null, true);
                    if (listP != null) {
                        arrayList.addAll(listP);
                    }
                } else {
                    this.K = false;
                }
                D();
                return arrayList;
            }
            ListingCardEntity listingCardEntity = (ListingCardEntity) it.next();
            this.G++;
            Object data = listingCardEntity.getData();
            CardGrid cardGrid = data instanceof CardGrid ? (CardGrid) data : null;
            GridWidgetItem widgetItem = cardGrid != null ? cardGrid.getWidgetItem() : null;
            in.swiggy.android.tejas.commons.instamart.grid.models.a aVar = widgetItem instanceof in.swiggy.android.tejas.commons.instamart.grid.models.a ? (in.swiggy.android.tejas.commons.instamart.grid.models.a) widgetItem : null;
            int size = (aVar == null || (items = aVar.getItems()) == null) ? 0 : items.size();
            Object data2 = listingCardEntity.getData();
            CardGrid cardGrid2 = data2 instanceof CardGrid ? (CardGrid) data2 : null;
            GridWidgetItem widgetItem2 = cardGrid2 != null ? cardGrid2.getWidgetItem() : null;
            in.swiggy.android.tejas.commons.instamart.grid.models.a aVar2 = widgetItem2 instanceof in.swiggy.android.tejas.commons.instamart.grid.models.a ? (in.swiggy.android.tejas.commons.instamart.grid.models.a) widgetItem2 : null;
            in.swiggy.android.tejas.commons.feature.c cVarH = aVar2 != null ? aVar2.h() : null;
            Object data3 = listingCardEntity.getData();
            CardGrid cardGrid3 = data3 instanceof CardGrid ? (CardGrid) data3 : null;
            in.swiggy.android.instamart_widgets.multivariant.viewmodel.f fVarT = cVarH != null ? t(cVarH, (cardGrid3 == null || (header = cardGrid3.getHeader()) == null) ? null : header.getHeaderStyling()) : null;
            if (objArr == false && aVar != null && size > 0) {
                E(aVar);
                ((in.swiggy.android.instamart_overlay_kit.minimxn.a) this.a0.v.getF87262a()).a(aVar.getItems(), aVar.h());
                objArr = true;
            }
            if (fVarT != null) {
                arrayList.add(fVarT);
            }
            dagger.a aVar3 = this.q;
            if (aVar3 == null) {
                Intrinsics.l("viewModelFactory");
                throw null;
            }
            in.swiggy.android.mvvm.base.a aVarC = ((in.swiggy.android.viewmodelfactoryutils.l) aVar3.get()).c(this.G, listingCardEntity, arrayList, null, BusinessLine.Instamart, new n(this, 0), (HashMap) this.l0.getF87262a());
            if (aVarC != null) {
                arrayList.add(aVarC);
                String str2 = fVarT != null ? (String) fVarT.w.getF87262a() : null;
                if (str2 != null && str2.length() != 0) {
                    in.swiggy.swiggy.mxn_kit.multivariant.a aVar4 = aVarC instanceof in.swiggy.swiggy.mxn_kit.multivariant.a ? (in.swiggy.swiggy.mxn_kit.multivariant.a) aVarC : null;
                    if (aVar4 != null) {
                        aVar4.Y(str2);
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0109  */
    /* JADX WARN: Code duplicated, block: B:40:0x012c  */
    /* JADX WARN: Code duplicated, block: B:41:0x012f  */
    /* JADX WARN: Code duplicated, block: B:44:0x013d  */
    /* JADX WARN: Code duplicated, block: B:45:0x0144  */
    /* JADX WARN: Code duplicated, block: B:50:0x0157  */
    /* JADX WARN: Code duplicated, block: B:56:0x019b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0195, code lost:
    
        if (r1 == r3) goto L53;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v29, types: [in.swiggy.koordinates.core.e, java.lang.String] */
    @Override // in.swiggy.android.imOverlay.multivariant.viewmodel.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(MiniMxNRequestData miniMxNRequestData, kotlin.coroutines.d dVar) throws Throwable {
        MultivariantMiniMxNUseCaseV2$fetchData$1 multivariantMiniMxNUseCaseV2$fetchData$1;
        in.swiggy.koordinates.core.e eVar;
        String str;
        String str2;
        String str3;
        in.swiggy.android.tejas.im.feature.k multivariate;
        String str4;
        String str5;
        String str6;
        IMProductWithAnalytics iMProductWithAnalyticsA;
        String strC;
        String strE;
        dagger.a aVar;
        Lazy lazy;
        Object obj;
        Integer intOrNull;
        String strValueOf;
        InstamartProduct item;
        if (dVar instanceof MultivariantMiniMxNUseCaseV2$fetchData$1) {
            multivariantMiniMxNUseCaseV2$fetchData$1 = (MultivariantMiniMxNUseCaseV2$fetchData$1) dVar;
            int i2 = multivariantMiniMxNUseCaseV2$fetchData$1.f52575g;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                multivariantMiniMxNUseCaseV2$fetchData$1.f52575g = i2 - Integer.MIN_VALUE;
            } else {
                multivariantMiniMxNUseCaseV2$fetchData$1 = new MultivariantMiniMxNUseCaseV2$fetchData$1(this, (ContinuationImpl) dVar);
            }
        } else {
            multivariantMiniMxNUseCaseV2$fetchData$1 = new MultivariantMiniMxNUseCaseV2$fetchData$1(this, (ContinuationImpl) dVar);
        }
        Object objK = multivariantMiniMxNUseCaseV2$fetchData$1.f52573e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = multivariantMiniMxNUseCaseV2$fetchData$1.f52575g;
        in.swiggy.android.imOverlay.multivariant.util.a aVar2 = this.W;
        Throwable th = null;
        if (i3 != 0) {
            if (i3 == 1) {
                str2 = multivariantMiniMxNUseCaseV2$fetchData$1.f52572d;
                str4 = multivariantMiniMxNUseCaseV2$fetchData$1.f52571c;
                str = multivariantMiniMxNUseCaseV2$fetchData$1.b;
                eVar = multivariantMiniMxNUseCaseV2$fetchData$1.f52570a;
                kotlin.l.b(objK);
            } else {
                if (i3 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(objK);
            }
            return (in.swiggy.android.tejas.f) objK;
        }
        kotlin.l.b(objK);
        dagger.a aVar3 = this.o;
        if (aVar3 == null) {
            Intrinsics.l("locationContext");
            throw null;
        }
        eVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) aVar3.get())).f85010f.getValue()).f84864a;
        Object obj2 = x().get();
        obj2.getClass();
        String strF = ((in.swiggy.android.instamart.repository.k) obj2).f(StoreType.PRIMARY);
        String strF2 = ((in.swiggy.android.instamart.repository.k) x().get()).f(StoreType.SECONDARY);
        String strC2 = ((in.swiggy.android.instamart.repository.k) x().get()).c();
        if (miniMxNRequestData == null || (multivariate = miniMxNRequestData.getMultivariate()) == null) {
            th = null;
            str = strF;
            str2 = strC2;
            str3 = strF2;
            str5 = str2;
            str6 = str;
            iMProductWithAnalyticsA = aVar2.a();
            strC = aVar2.c();
            strE = aVar2.e();
            aVar = this.p;
            if (aVar != null) {
                Throwable th2 = th;
                Intrinsics.l("miniMxNRepository");
                throw th2;
            }
            Object obj3 = aVar.get();
            obj3.getClass();
            in.swiggy.android.instamart.repository.j jVar = (in.swiggy.android.instamart.repository.j) obj3;
            String strB = aVar2.b();
            double d2 = eVar.f85061a;
            double d3 = eVar.b;
            String strD = aVar2.d();
            String strB2 = aVar2.b();
            lazy = this.i0;
            if (((String) lazy.getF87262a()) != null) {
                obj = this.j0;
            } else {
                obj = th;
            }
            String str7 = (String) lazy.getF87262a();
            if (str6 != null) {
                intOrNull = StringsKt.toIntOrNull(str6);
            } else {
                intOrNull = th;
            }
            if (iMProductWithAnalyticsA != null || (item = iMProductWithAnalyticsA.getItem()) == null) {
                strValueOf = th;
            } else {
                strValueOf = String.valueOf(item.getInStock());
            }
            kotlinx.coroutines.flow.n nVarA = jVar.a(strB, d2, d3, new in.swiggy.android.tejas.im.feature.k(obj, strC, strE, new Integer(2), str7, null, new in.swiggy.android.tejas.im.feature.l(strE, strValueOf, intOrNull), 32), strD, strB2, str6, str3, str5);
            ?? r1 = th;
            multivariantMiniMxNUseCaseV2$fetchData$1.f52570a = r1;
            multivariantMiniMxNUseCaseV2$fetchData$1.b = r1;
            multivariantMiniMxNUseCaseV2$fetchData$1.f52571c = r1;
            multivariantMiniMxNUseCaseV2$fetchData$1.f52572d = r1;
            multivariantMiniMxNUseCaseV2$fetchData$1.f52575g = 2;
            objK = kotlinx.coroutines.flow.i.k(nVarA, multivariantMiniMxNUseCaseV2$fetchData$1);
        } else {
            dagger.a aVar4 = this.p;
            if (aVar4 == null) {
                Intrinsics.l("miniMxNRepository");
                throw null;
            }
            Object obj4 = aVar4.get();
            obj4.getClass();
            kotlinx.coroutines.flow.n nVarA2 = ((in.swiggy.android.instamart.repository.j) obj4).a(aVar2.b(), eVar.f85061a, eVar.b, multivariate, aVar2.d(), aVar2.b(), strF, strF2, strC2);
            str = strF;
            str2 = strC2;
            multivariantMiniMxNUseCaseV2$fetchData$1.f52570a = eVar;
            multivariantMiniMxNUseCaseV2$fetchData$1.b = str;
            multivariantMiniMxNUseCaseV2$fetchData$1.f52571c = strF2;
            multivariantMiniMxNUseCaseV2$fetchData$1.f52572d = str2;
            multivariantMiniMxNUseCaseV2$fetchData$1.f52575g = 1;
            objK = kotlinx.coroutines.flow.i.k(nVarA2, multivariantMiniMxNUseCaseV2$fetchData$1);
            if (objK != coroutineSingletons) {
                str4 = strF2;
            }
        }
        return coroutineSingletons;
        in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) objK;
        if (fVar != null) {
            return fVar;
        }
        str3 = str4;
        str5 = str2;
        str6 = str;
        iMProductWithAnalyticsA = aVar2.a();
        strC = aVar2.c();
        strE = aVar2.e();
        aVar = this.p;
        if (aVar != null) {
            Throwable th3 = th;
            Intrinsics.l("miniMxNRepository");
            throw th3;
        }
        Object obj5 = aVar.get();
        obj5.getClass();
        in.swiggy.android.instamart.repository.j jVar2 = (in.swiggy.android.instamart.repository.j) obj5;
        String strB3 = aVar2.b();
        double d4 = eVar.f85061a;
        double d5 = eVar.b;
        String strD2 = aVar2.d();
        String strB4 = aVar2.b();
        lazy = this.i0;
        if (((String) lazy.getF87262a()) != null) {
            obj = this.j0;
        } else {
            obj = th;
        }
        String str8 = (String) lazy.getF87262a();
        if (str6 != null) {
            intOrNull = StringsKt.toIntOrNull(str6);
        } else {
            intOrNull = th;
        }
        if (iMProductWithAnalyticsA != null) {
            strValueOf = th;
        } else {
            strValueOf = th;
        }
        kotlinx.coroutines.flow.n nVarA3 = jVar2.a(strB3, d4, d5, new in.swiggy.android.tejas.im.feature.k(obj, strC, strE, new Integer(2), str8, null, new in.swiggy.android.tejas.im.feature.l(strE, strValueOf, intOrNull), 32), strD2, strB4, str6, str3, str5);
        ?? r2 = th;
        multivariantMiniMxNUseCaseV2$fetchData$1.f52570a = r2;
        multivariantMiniMxNUseCaseV2$fetchData$1.b = r2;
        multivariantMiniMxNUseCaseV2$fetchData$1.f52571c = r2;
        multivariantMiniMxNUseCaseV2$fetchData$1.f52572d = r2;
        multivariantMiniMxNUseCaseV2$fetchData$1.f52575g = 2;
        objK = kotlinx.coroutines.flow.i.k(nVarA3, multivariantMiniMxNUseCaseV2$fetchData$1);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0090  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // in.swiggy.android.imOverlay.multivariant.viewmodel.m
    public final void o(in.swiggy.android.tejas.im.feature.k kVar, String str) throws Throwable {
        String str2 = str;
        kVar.getClass();
        str2.getClass();
        Lazy lazy = this.i0;
        Throwable th = null;
        MiniMxNRequestData miniMxNRequestData = new MiniMxNRequestData(in.swiggy.android.tejas.im.feature.k.a(kVar, ((String) lazy.getF87262a()) != null ? this.j0 : null, null, (String) lazy.getF87262a(), 98), str2);
        ObservableArrayList observableArrayList = this.f52636l;
        int i2 = 0;
        for (Object obj : observableArrayList) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                Throwable th2 = th;
                a0.p();
                throw th2;
            }
            in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) obj;
            if (aVar instanceof in.swiggy.android.mxn.grid.nativemxn.u) {
                in.swiggy.android.mxn.grid.nativemxn.u uVar = (in.swiggy.android.mxn.grid.nativemxn.u) aVar;
                if (Intrinsics.e(uVar.k3, str2)) {
                    in.swiggy.android.instamart_widgets.multivariant.viewmodel.g gVar = this.f0;
                    if (gVar == null) {
                        in.swiggy.android.instamart_widgets.multivariant.viewmodel.g gVar2 = new in.swiggy.android.instamart_widgets.multivariant.viewmodel.g(ItemWidgetType.VIEW_TYPE_OIC_V4_LITE, uVar.Z1, uVar.F4, uVar.Y1, new in.swiggy.android.commonsui.view.decorations.d(false, Integer.valueOf(in.swiggy.android.commonsui.ui.g.dimen_12dp), Integer.valueOf(in.swiggy.android.commonsui.ui.g.dimen_16dp), Integer.valueOf(in.swiggy.android.commonsui.ui.g.dimen_8dp)));
                        this.f0 = gVar2;
                        gVar = gVar2;
                    }
                    gVar.Y(uVar.k3);
                    observableArrayList.remove(i2);
                    observableArrayList.add(i2, gVar);
                } else {
                    th = th;
                }
            } else {
                th = th;
            }
            str2 = str;
            i2 = i3;
            th = th;
        }
        B(miniMxNRequestData, false);
    }

    @Override // in.swiggy.android.imOverlay.multivariant.viewmodel.m
    public final List p(in.swiggy.android.tejas.im.feature.k kVar, boolean z) {
        List listC;
        List items;
        IMProductWithAnalytics iMProductWithAnalyticsA = this.W.a();
        if (iMProductWithAnalyticsA != null) {
            ((in.swiggy.android.tejas.commons.transformers.f) this.m0.getF87262a()).getClass();
            List<Variation> variations = iMProductWithAnalyticsA.getItem().getVariations();
            InstamartProduct item = iMProductWithAnalyticsA.getItem();
            List<Variation> variations2 = item.getVariations();
            String frontSpinId = iMProductWithAnalyticsA.getFrontSpinId();
            List<Variation> list = variations2;
            ArrayList arrayList = new ArrayList(b0.q(list, 10));
            for (Variation variation : list) {
                arrayList.add(variation.copy(((-9) & 1) != 0 ? variation.itemId : null, ((-9) & 2) != 0 ? variation.spinId : null, ((-9) & 4) != 0 ? variation.storeId : null, ((-9) & 8) != 0 ? variation.name : null, ((-9) & 16) != 0 ? variation.quantityPrimaryDescription : null, ((-9) & 32) != 0 ? variation.quantitySecondaryDescription : null, ((-9) & 64) != 0 ? variation.subCategoryType : null, ((-9) & 128) != 0 ? variation.brandName : null, ((-9) & 256) != 0 ? variation.images : null, ((-9) & 512) != 0 ? variation.mediaItems : null, ((-9) & 1024) != 0 ? variation.isListingVariant : frontSpinId != null ? Intrinsics.e(variation.getSpinId(), frontSpinId) : variation.isListingVariant(), ((-9) & Barcode.FORMAT_PDF417) != 0 ? variation.isSuperSaver : false, ((-9) & 4096) != 0 ? variation.price : null, ((-9) & 8192) != 0 ? variation.category : null, ((-9) & 16384) != 0 ? variation.dimension : null, ((-9) & MessageValidator.MAX_MESSAGE_LEN) != 0 ? variation.slotInfo : null, ((-9) & Streams.DEFAULT_BUFFER_SIZE) != 0 ? variation.cartConstraintsInfo : null, ((-9) & 131072) != 0 ? variation.weightInfo : null, ((-9) & 262144) != 0 ? variation.inStock : false, ((-9) & 524288) != 0 ? variation.couponLessOffers : null, ((-9) & 1048576) != 0 ? variation.isStockLimited : false, ((-9) & 2097152) != 0 ? variation.shipmentId : null, ((-9) & 4194304) != 0 ? variation.shortDescription : null, ((-9) & 8388608) != 0 ? variation.shipmentIdV2 : null, ((-9) & 16777216) != 0 ? variation.externalPharmacyItem : false, ((-9) & 33554432) != 0 ? variation.isRxRequired : false, ((-9) & 67108864) != 0 ? variation.isKycRequired : false, ((-9) & 134217728) != 0 ? variation.rxTag : null, ((-9) & 268435456) != 0 ? variation.healthTag : null, ((-9) & 536870912) != 0 ? variation.defaultTag : z.c(new DefaultTag("", null, "text_high_emphasis", "FONT_NAME_V2_BODY3_NEUTRAL_BOLD", "#F6F6F9", z.c(variation.getQuantityPrimaryDescription()))), ((-9) & 1073741824) != 0 ? variation.vegClassifier : null, ((-9) & Integer.MIN_VALUE) != 0 ? variation.attributeTags : null, (131071 & 1) != 0 ? variation.isPrintItem : false, (131071 & 2) != 0 ? variation.printAttributes : null, (131071 & 4) != 0 ? variation.sla : null, (131071 & 8) != 0 ? variation.instamartProductRating : null, (131071 & 16) != 0 ? variation.isWishListed : false, (131071 & 32) != 0 ? variation.aiAttributeTags : null, (131071 & 64) != 0 ? variation.emiInfo : null, (131071 & 128) != 0 ? variation.offerPanels : null, (131071 & 256) != 0 ? variation.offerCallout : null, (131071 & 512) != 0 ? variation.stealDealInfo : null, (131071 & 1024) != 0 ? variation.superCategory : null, (131071 & Barcode.FORMAT_PDF417) != 0 ? variation.obdCallOut : null, (131071 & 4096) != 0 ? variation.prebookInfo : null, (131071 & 8192) != 0 ? variation.quantityLeftText : null, (131071 & 16384) != 0 ? variation.isSwitchItem : false, (131071 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? variation.switchStyleAttributes : null, (131071 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? variation.styleAttributes : null));
            }
            int size = 0;
            if (arrayList.isEmpty()) {
                listC = z.c(iMProductWithAnalyticsA);
            } else {
                ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
                int i2 = 0;
                for (Object obj : arrayList) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        a0.p();
                        throw null;
                    }
                    Variation variation2 = (Variation) obj;
                    InstamartProduct instamartProductCopy$default = InstamartProduct.copy$default(item, null, null, null, null, z.c(variation2), null, null, false, false, false, null, androidx.compose.ui.unit.a.g(), null, null, null, null, null, 129007, null);
                    String spinId = variation2.getSpinId();
                    AnalyticsData analyticsData = iMProductWithAnalyticsA.getAnalyticsData();
                    ArrayList arrayList3 = arrayList2;
                    arrayList3.add(IMProductWithAnalytics.copy$default(iMProductWithAnalyticsA, instamartProductCopy$default, analyticsData != null ? AnalyticsData.copy$default(analyticsData, null, null, null, null, null, Integer.valueOf(i2), null, null, 223, null) : null, spinId, null, null, false, 56, null));
                    arrayList2 = arrayList3;
                    i2 = i3;
                }
                listC = arrayList2;
            }
            GridHeaderData gridHeaderData = new GridHeaderData("Select Variant", "", null, "", new HeaderStyling(new Padding(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), 0, "text_low_emphasis", "", LabelFont.V2Body2NeutralMedium, LabelFont.Regular, false, 0, null, null, null, null, 3584, null), null, "", null, null, false, false, null, null, null, false, "", null, null, null, 474016, null);
            int size2 = variations.size();
            EmptyList emptyList = EmptyList.f87280a;
            GridLayout gridLayout = new GridLayout(1, size2, false, false, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), new CornerRadius(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), new ContainerStyle(new Padding(16.0f, 12.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), "", new CornerRadius(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), new GradientStyle(emptyList, 0, null, 0, 0, 28, null), null, null, null, null, null, 496, null), null, false, null, null, "", new WidgetBorderStyle(null, null, null, null), null, GridItemOrdering.COLUMN_WISE, null, "", null, null, null, null, null);
            ItemWidgetType itemWidgetType = ItemWidgetType.VIEW_TYPE_OIC_V4_LITE;
            DimensionType dimensionType = DimensionType.TYPE_RELATIVE;
            in.swiggy.android.tejas.commons.instamart.grid.models.a aVar = new in.swiggy.android.tejas.commons.instamart.grid.models.a(itemWidgetType, listC, new ItemStyle(new Dimension(dimensionType, 0.32f, DimensionReference.RELATIVE_DIMENSION_REFERENCE_CONTAINER_WIDTH), new Dimension(dimensionType, 1.0f, DimensionReference.RELATIVE_DIMENSION_REFERENCE_WIDTH), null, null, null, null, 60, null), ClusterThemeType.THEME_TYPE_INVALID, null, null, null, 2016);
            String parentProductId = iMProductWithAnalyticsA.getItem().getParentProductId();
            if (parentProductId == null) {
                parentProductId = iMProductWithAnalyticsA.getItem().getProductId();
            }
            GridEntity gridEntity = new GridEntity(new CardGrid(gridHeaderData, gridLayout, aVar, parentProductId, null, null, false, null, null, false, false, null, null, null, 16368, null), "", null, null, null, false, null, null, null, 508, null);
            GridWidgetItem widgetItem = gridEntity.getData().getWidgetItem();
            in.swiggy.android.tejas.commons.instamart.grid.models.a aVar2 = widgetItem instanceof in.swiggy.android.tejas.commons.instamart.grid.models.a ? (in.swiggy.android.tejas.commons.instamart.grid.models.a) widgetItem : null;
            if (aVar2 != null && (items = aVar2.getItems()) != null) {
                size = items.size();
            }
            if (aVar2 != null && size > 0) {
                E(aVar2);
                ((in.swiggy.android.instamart_overlay_kit.minimxn.a) this.a0.v.getF87262a()).a(aVar2.getItems(), null);
            }
            dagger.a aVar3 = this.q;
            if (aVar3 == null) {
                Intrinsics.l("viewModelFactory");
                throw null;
            }
            in.swiggy.android.mvvm.base.a aVarC = ((in.swiggy.android.viewmodelfactoryutils.l) aVar3.get()).c(1, gridEntity, emptyList, null, BusinessLine.Instamart, new n(this, 4), (HashMap) this.l0.getF87262a());
            if (aVarC != null) {
                return z.c(aVarC);
            }
        }
        return null;
    }

    @Override // in.swiggy.android.imOverlay.multivariant.viewmodel.m
    public final List q() {
        return (List) this.o0.getF87262a();
    }

    @Override // in.swiggy.android.imOverlay.multivariant.viewmodel.m
    public final HashMap r() {
        return (HashMap) this.h0.getF87262a();
    }

    @Override // in.swiggy.android.imOverlay.multivariant.viewmodel.m
    public final in.swiggy.android.commonsui.view.decorations.d s() {
        return (in.swiggy.android.commonsui.view.decorations.d) this.q0.getF87262a();
    }

    @Override // in.swiggy.android.imOverlay.multivariant.viewmodel.m
    /* JADX INFO: renamed from: w */
    public final k d() {
        return (i) this.n0.getF87262a();
    }

    @Override // in.swiggy.android.imOverlay.multivariant.viewmodel.m
    public final void y(in.swiggy.android.tejas.g gVar) {
        gVar.getClass();
        ObservableArrayList observableArrayList = this.f52636l;
        observableArrayList.clear();
        boolean z = gVar.a() instanceof in.swiggy.android.tejas.commons.error.c;
        MiniMxNRequestData miniMxNRequestData = this.F;
        List listP = p(miniMxNRequestData != null ? miniMxNRequestData.getMultivariate() : null, z);
        if (listP != null) {
            observableArrayList.addAll(listP);
        } else {
            this.d0.d(gVar.a(), new in.swiggy.android.logging.error.a(this.W.d(), "mReferrer", null), gVar.c());
            this.f52633i.f(true);
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00bb  */
    @Override // in.swiggy.android.imOverlay.multivariant.viewmodel.m
    public final void z(in.swiggy.android.tejas.feature.listing.l lVar, boolean z, String str) {
        d0 d0Var;
        boolean z2;
        List items;
        lVar.getClass();
        if (z || str == null || str.length() == 0) {
            super.z(lVar, true, str);
            if (this.g0) {
                return;
            }
            String strE = this.W.e();
            if (StringsKt.T(strE) || (d0Var = this.Z) == null) {
                return;
            }
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            kotlinx.coroutines.n.w(d0Var, kotlinx.coroutines.internal.m.f88127a, null, new MultivariantMiniMxNUseCaseV2$triggerAutoScrollToPreferredSpin$1(this, strE, null), 2);
            return;
        }
        List listI = lVar.i();
        MiniMxNRequestData miniMxNRequestData = this.F;
        String strH = lVar.h();
        if (strH == null) {
            strH = "";
        }
        this.I = strH;
        int i2 = 0;
        for (Object obj : listI) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            ListingCardEntity listingCardEntity = (ListingCardEntity) obj;
            Object data = listingCardEntity.getData();
            CardGrid cardGrid = data instanceof CardGrid ? (CardGrid) data : null;
            GridWidgetItem widgetItem = cardGrid != null ? cardGrid.getWidgetItem() : null;
            in.swiggy.android.tejas.commons.instamart.grid.models.a aVar = widgetItem instanceof in.swiggy.android.tejas.commons.instamart.grid.models.a ? (in.swiggy.android.tejas.commons.instamart.grid.models.a) widgetItem : null;
            if (((aVar == null || (items = aVar.getItems()) == null) ? 0 : items.size()) > 0) {
                if ((aVar != null ? aVar.h() : null) != null) {
                    dagger.a aVar2 = this.q;
                    if (aVar2 == null) {
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    }
                    in.swiggy.android.mvvm.base.a aVarC = ((in.swiggy.android.viewmodelfactoryutils.l) aVar2.get()).c(i3, listingCardEntity, EmptyList.f87280a, null, BusinessLine.Instamart, new n(this, 3), this.Y);
                    if (aVarC != null) {
                        ObservableArrayList observableArrayList = this.f52636l;
                        Iterator<T> it = observableArrayList.iterator();
                        int i4 = 0;
                        while (true) {
                            if (!it.hasNext()) {
                                i4 = -1;
                                break;
                            }
                            in.swiggy.android.mvvm.base.a aVar3 = (in.swiggy.android.mvvm.base.a) it.next();
                            if (!(aVar3 instanceof in.swiggy.swiggy.mxn_kit.multivariant.a)) {
                                z2 = false;
                            } else if (Intrinsics.e(((in.swiggy.swiggy.mxn_kit.multivariant.a) aVar3).V(), miniMxNRequestData != null ? miniMxNRequestData.getUniqueTag() : null)) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                break;
                            } else {
                                i4++;
                            }
                        }
                        if (i4 >= 0) {
                            observableArrayList.remove(i4);
                            observableArrayList.add(i4, aVarC);
                            String uniqueTag = miniMxNRequestData != null ? miniMxNRequestData.getUniqueTag() : null;
                            if (uniqueTag != null && uniqueTag.length() != 0) {
                                in.swiggy.swiggy.mxn_kit.multivariant.a aVar4 = aVarC instanceof in.swiggy.swiggy.mxn_kit.multivariant.a ? (in.swiggy.swiggy.mxn_kit.multivariant.a) aVarC : null;
                                if (aVar4 != null) {
                                    aVar4.Y(uniqueTag);
                                }
                            }
                        }
                        E(aVar);
                        ((in.swiggy.android.instamart_overlay_kit.minimxn.a) this.a0.v.getF87262a()).a(aVar.getItems(), aVar.h());
                        return;
                    }
                    return;
                }
            }
            i2 = i3;
        }
    }
}
