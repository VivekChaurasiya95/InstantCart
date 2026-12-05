package in.swiggy.android.tejas.feature.tracking.remindNudge.transformers;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        in.swiggy.android.tejas.feature.tracking.remindNudge.model.a aVar = (in.swiggy.android.tejas.feature.tracking.remindNudge.model.a) obj;
        aVar.getClass();
        if (aVar.getHeaderInfo() == null || aVar.getSubHeaderInfo() == null) {
            return null;
        }
        return new in.swiggy.android.tejas.feature.tracking.remindNudge.model.b(aVar.getHeaderInfo(), aVar.getSubHeaderInfo(), aVar.getButtonCta(), aVar.getDelayTimer(), aVar.getFrequencyCappingInfo());
    }
}
