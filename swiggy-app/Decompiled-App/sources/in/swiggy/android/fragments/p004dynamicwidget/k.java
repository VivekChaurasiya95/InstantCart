package in.swiggy.android.fragments.p004dynamicwidget;

import android.content.SharedPreferences;
import in.swiggy.android.cappingsdk.b;
import in.swiggy.android.cappingsdk.f;
import in.swiggy.android.feature.crosspollination.a;
import in.swiggy.android.network.interceptors.v;
import in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping;
import in.swiggy.android.tejas.feature.home.model.pageconfig.PopUpPeriodicFrequencyCap;
import java.util.concurrent.TimeUnit;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes6.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f51422a;
    public final b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f51423c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f51424d;

    public k(SharedPreferences sharedPreferences, b bVar, a aVar, f fVar) {
        sharedPreferences.getClass();
        bVar.getClass();
        aVar.getClass();
        fVar.getClass();
        this.f51422a = sharedPreferences;
        this.b = bVar;
        this.f51423c = aVar;
        this.f51424d = fVar;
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
    public final Object a(in.swiggy.android.tejas.feature.home.model.pageconfig.f fVar, ContinuationImpl continuationImpl) {
        FrequencyCapping frequencyCapping;
        String entityId = fVar.getEntityId();
        String entityType = fVar.getEntityType();
        FrequencyCapping frequencyCapping2 = fVar.getFrequencyCapping();
        entityId.getClass();
        entityType.getClass();
        b bVar = this.b;
        boolean zA = false;
        if (v.t(bVar.f30839c, "enable_periodic_frequency_cap", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT) && fVar.getPopUpPeriodicFrequencyCap() != null) {
            String entityId2 = fVar.getEntityId();
            Long serverTimeStamp = fVar.getServerTimeStamp();
            long jLongValue = serverTimeStamp != null ? serverTimeStamp.longValue() : System.currentTimeMillis();
            PopUpPeriodicFrequencyCap popUpPeriodicFrequencyCap = fVar.getPopUpPeriodicFrequencyCap();
            int txCount = popUpPeriodicFrequencyCap != null ? popUpPeriodicFrequencyCap.getTxCount() : 0;
            PopUpPeriodicFrequencyCap popUpPeriodicFrequencyCap2 = fVar.getPopUpPeriodicFrequencyCap();
            zA = this.f51424d.a(txCount, entityId2, jLongValue, TimeUnit.DAYS.toMillis(popUpPeriodicFrequencyCap2 != null ? popUpPeriodicFrequencyCap2.getDyCount() : 0L));
        } else {
            if (bVar.b() && (frequencyCapping = fVar.getFrequencyCapping()) != null && frequencyCapping.getCappingEnabled()) {
                return (bVar.b() && frequencyCapping2 != null && frequencyCapping2.getCappingEnabled()) ? ((in.swiggy.android.cappingsdk.core.b) bVar.b.get()).c(frequencyCapping2.getCappingMode(), entityId, ((in.swiggy.android.repositories.saveablecontexts.f) bVar.f30838a).A(), continuationImpl) : Boolean.TRUE;
            }
            String entityId3 = !com.google.android.play.core.appupdate.b.t0(fVar.getEntityId()) ? fVar.getEntityId() : fVar.getUrl();
            if ((com.google.android.play.core.appupdate.b.t0(entityId3) ? 0 : Integer.valueOf(this.f51422a.getInt(entityId3, 0)).intValue()) < fVar.getMaxCount()) {
                zA = true;
            }
        }
        return Boolean.valueOf(zA);
    }
}
