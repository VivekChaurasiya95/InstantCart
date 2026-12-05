package in.swiggy.android.instamart_tooltip_kit;

import android.content.Context;
import android.content.SharedPreferences;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.mndutils.datamodel.InstamartToolTipUrls;
import in.swiggy.android.mndutils.datamodel.ToolTipType;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamart_tooltip_kit.InstamartLabelTooltipUtils$preloadTooltipAssets$1", f = "InstamartLabelTooltipUtils.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class InstamartLabelTooltipUtils$preloadTooltipAssets$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SharedPreferences f54293a;
    public final /* synthetic */ IFeatureFlags b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f54294c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartLabelTooltipUtils$preloadTooltipAssets$1(SharedPreferences sharedPreferences, IFeatureFlags iFeatureFlags, Context context, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f54293a = sharedPreferences;
        this.b = iFeatureFlags;
        this.f54294c = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new InstamartLabelTooltipUtils$preloadTooltipAssets$1(this.f54293a, this.b, this.f54294c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InstamartLabelTooltipUtils$preloadTooltipAssets$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        Boolean bool = in.swiggy.dls.im.componentkit.utils.f.f84341a;
        SharedPreferences sharedPreferences = this.f54293a;
        in.swiggy.dls.im.componentkit.utils.f.a(sharedPreferences);
        List list = u.b;
        int iA = kotlin.collections.o0.a(kotlin.collections.b0.q(list, 10));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        for (Object obj2 : list) {
            Boolean bool2 = o1.f54402a;
            linkedHashMap.put(obj2, Boolean.valueOf(o1.f(sharedPreferences, this.b, (ToolTipType) obj2, null)));
        }
        BucketKey$BucketKeyValue bucketKey$BucketKeyValue = u.f54442a;
        InstamartToolTipUrls instamartToolTipUrlsH = u.h(sharedPreferences);
        instamartToolTipUrlsH.getClass();
        ListBuilder listBuilderB = kotlin.collections.z.b();
        Object obj3 = linkedHashMap.get(ToolTipType.HANDPICKED);
        Boolean bool3 = Boolean.TRUE;
        if (Intrinsics.e(obj3, bool3)) {
            listBuilderB.add(instamartToolTipUrlsH.f57095a);
        }
        if (Intrinsics.e(linkedHashMap.get(ToolTipType.GOURMET), bool3)) {
            listBuilderB.add(instamartToolTipUrlsH.b);
        }
        if (Intrinsics.e(linkedHashMap.get(ToolTipType.MAXSAVERR), bool3)) {
            listBuilderB.add(instamartToolTipUrlsH.f57096c);
        }
        if (Intrinsics.e(linkedHashMap.get(ToolTipType.INSTARUSH), bool3)) {
            listBuilderB.add(instamartToolTipUrlsH.f57097d);
        }
        if (Intrinsics.e(linkedHashMap.get(ToolTipType.SWITCH), bool3)) {
            listBuilderB.add(instamartToolTipUrlsH.f57100g);
            listBuilderB.add(instamartToolTipUrlsH.f57101h);
        }
        ListBuilder listBuilderA = kotlin.collections.z.a(listBuilderB);
        ArrayList arrayList = new ArrayList();
        ListIterator listIterator = listBuilderA.listIterator(0);
        while (true) {
            kotlin.collections.builders.d dVar = (kotlin.collections.builders.d) listIterator;
            if (!dVar.hasNext()) {
                break;
            }
            Object next = dVar.next();
            if (!StringsKt.T((String) next)) {
                arrayList.add(next);
            }
        }
        List<String> listE0 = CollectionsKt.E0(CollectionsKt.H0(arrayList));
        if (listE0.isEmpty()) {
            return Unit.f87273a;
        }
        AtomicInteger atomicInteger = new AtomicInteger(0);
        AtomicInteger atomicInteger2 = new AtomicInteger(0);
        for (String str : listE0) {
            Context context = this.f54294c;
            ((com.bumptech.glide.l) com.bumptech.glide.c.b(context).f(context).o().X(str).C(new com.bumptech.glide.load.engine.d(u.f54442a))).K(new s(atomicInteger2, atomicInteger, listE0)).Z();
        }
        return Unit.f87273a;
    }
}
