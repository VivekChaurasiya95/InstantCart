package in.swiggy.android.feature.featureFlags.v2.usecase;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.work.impl.model.p;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.g;
import in.swiggy.android.tejas.oldapi.network.responses.h;
import in.swiggy.android.tejas.oldapi.network.responses.m;
import in.swiggy.android.tejas.oldapi.network.responses.u;
import in.swiggy.android.tejas.oldapi.network.responses.z;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.featureFlags.v2.usecase.ToingRefereeUseCase$invokeApiCallIfNeeded$1", f = "ToingRefereeUseCase.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/android/tejas/oldapi/network/responses/z;", "responseData", "", "<anonymous>", "(Lin/swiggy/android/tejas/f;)V"}, k = 3, mv = {2, 2, 0})
final class ToingRefereeUseCase$invokeApiCallIfNeeded$1 extends SuspendLambda implements Function2<f, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f48737a;
    public final /* synthetic */ b b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToingRefereeUseCase$invokeApiCallIfNeeded$1(b bVar, d dVar) {
        super(2, dVar);
        this.b = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        ToingRefereeUseCase$invokeApiCallIfNeeded$1 toingRefereeUseCase$invokeApiCallIfNeeded$1 = new ToingRefereeUseCase$invokeApiCallIfNeeded$1(this.b, dVar);
        toingRefereeUseCase$invokeApiCallIfNeeded$1.f48737a = obj;
        return toingRefereeUseCase$invokeApiCallIfNeeded$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ToingRefereeUseCase$invokeApiCallIfNeeded$1) create((f) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        float f2;
        List<h> dynamicValues;
        Float aspectRatio;
        List<h> dynamicValues2;
        Float aspectRatio2;
        b bVar = this.b;
        ObservableBoolean observableBoolean = bVar.f48743d;
        f fVar = (f) this.f48737a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        if (fVar instanceof in.swiggy.android.tejas.h) {
            ObservableInt observableInt = bVar.f48750k;
            ObservableField observableField = bVar.f48751l;
            z zVar = (z) ((in.swiggy.android.tejas.commons.api.models.a) ((in.swiggy.android.tejas.h) fVar).c()).getData();
            if (zVar != null) {
                in.swiggy.android.tejas.oldapi.network.responses.l giftRevealData = zVar.getGiftRevealData();
                ObservableField observableField2 = bVar.f48749j;
                if (giftRevealData != null) {
                    observableField2.f(giftRevealData.getLottieId());
                    String title = giftRevealData.getTitle();
                    if (title == null) {
                        title = "";
                    }
                    bVar.n = title;
                    bVar.o = "";
                    u lottieConfig = giftRevealData.getLottieConfig();
                    float fFloatValue = (lottieConfig == null || (aspectRatio2 = lottieConfig.getAspectRatio()) == null) ? 1.0f : aspectRatio2.floatValue();
                    f2 = fFloatValue > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? fFloatValue : 1.0f;
                    dagger.a aVar = bVar.f48748i;
                    if (aVar == null) {
                        Intrinsics.l("contextService");
                        throw null;
                    }
                    float fD = ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) aVar.get())).b.d() * f2;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    u lottieConfig2 = giftRevealData.getLottieConfig();
                    if (lottieConfig2 != null && (dynamicValues2 = lottieConfig2.getDynamicValues()) != null) {
                        for (h hVar : dynamicValues2) {
                            String key = hVar.getKey();
                            if (key == null) {
                                key = "";
                            }
                            String value = hVar.getValue();
                            if (value == null) {
                                value = "";
                            }
                            linkedHashMap.put(key, value);
                        }
                    }
                    bVar.f48752m = giftRevealData.getCtaLink();
                    observableField.f(linkedHashMap);
                    observableInt.f((int) fD);
                    String lottieId = giftRevealData.getLottieId();
                    observableBoolean.f(!(lottieId == null || lottieId.length() == 0));
                } else {
                    m giftRevealErrorData = zVar.getGiftRevealErrorData();
                    observableField2.f(giftRevealErrorData.getLottieId());
                    String title2 = giftRevealErrorData.getTitle();
                    if (title2 == null) {
                        title2 = "";
                    }
                    bVar.n = title2;
                    String subTitle = giftRevealErrorData.getSubTitle();
                    if (subTitle == null) {
                        subTitle = "";
                    }
                    bVar.o = subTitle;
                    u lottieConfig3 = giftRevealErrorData.getLottieConfig();
                    float fFloatValue2 = (lottieConfig3 == null || (aspectRatio = lottieConfig3.getAspectRatio()) == null) ? 1.0f : aspectRatio.floatValue();
                    f2 = fFloatValue2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? fFloatValue2 : 1.0f;
                    dagger.a aVar2 = bVar.f48748i;
                    if (aVar2 == null) {
                        Intrinsics.l("contextService");
                        throw null;
                    }
                    float fD2 = ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) aVar2.get())).b.d() * f2;
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    u lottieConfig4 = giftRevealErrorData.getLottieConfig();
                    if (lottieConfig4 != null && (dynamicValues = lottieConfig4.getDynamicValues()) != null) {
                        for (h hVar2 : dynamicValues) {
                            String key2 = hVar2.getKey();
                            if (key2 == null) {
                                key2 = "";
                            }
                            String value2 = hVar2.getValue();
                            if (value2 == null) {
                                value2 = "";
                            }
                            linkedHashMap2.put(key2, value2);
                        }
                    }
                    bVar.f48752m = giftRevealErrorData.getCtaLink();
                    observableField.f(linkedHashMap2);
                    observableInt.f((int) fD2);
                    String lottieId2 = giftRevealErrorData.getLottieId();
                    observableBoolean.f(!(lottieId2 == null || lottieId2.length() == 0));
                }
            } else {
                observableBoolean.f(false);
            }
            dagger.a aVar3 = bVar.f48745f;
            if (observableBoolean.b) {
                in.swiggy.android.analytics.interfaces.a aVar4 = (in.swiggy.android.analytics.interfaces.a) aVar3.get();
                String str = bVar.n;
                if (str == null) {
                    str = "-";
                }
                ((in.swiggy.android.analytics.interfaces.a) aVar3.get()).a(aVar4.f(9999, "food-page", "impression-halfcard", str, JSONObjectInstrumentation.toString(new JSONObject(p0.g(new Pair("flow_type", "referee"), new Pair("Title", String.valueOf(bVar.n)), new Pair("Subtitle", String.valueOf(bVar.o)))))));
            }
        } else {
            if (!(fVar instanceof g)) {
                p.j();
                return null;
            }
            observableBoolean.f(false);
        }
        return Unit.f87273a;
    }
}
