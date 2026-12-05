package in.swiggy.android.track.v4.viewmodels;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.swiggy.gandalf.widgets.v2.StylizedText;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.track.v4.repository.TrackOrderType;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.x;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes7.dex */
public final class i extends in.swiggy.android.mvvm.aarch.a {
    public int A;
    public boolean B;
    public final Lazy C;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.track.v4.repository.a f67503d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.track.v4.navigation.b f67504e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.tejas.commons.transformers.c f67505f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.address.v2.usecase.c f67506g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.tejas.deliveryInstructions.usecase.a f67507h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f67508i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f67509j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final IFeatureFlags f67510k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final q0 f67511l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final e0 f67512m;
    public final q0 n;
    public final e0 o;
    public final MutableLiveData p;
    public final MutableLiveData q;
    public final MutableLiveData r;
    public final MutableLiveData s;
    public final MutableLiveData t;
    public final MutableLiveData u;
    public String v;
    public TrackOrderType w;
    public String x;
    public String y;
    public Map z;

    public i(in.swiggy.android.track.v4.repository.a aVar, in.swiggy.android.track.v4.navigation.b bVar, in.swiggy.android.tejas.commons.transformers.c cVar, in.swiggy.android.tejas.feature.address.v2.usecase.c cVar2, in.swiggy.android.tejas.deliveryInstructions.usecase.a aVar2, in.swiggy.android.analytics.interfaces.a aVar3, in.swiggy.android.mvvm.services.k kVar, IFeatureFlags iFeatureFlags) {
        bVar.getClass();
        cVar.getClass();
        aVar3.getClass();
        kVar.getClass();
        iFeatureFlags.getClass();
        this.f67503d = aVar;
        this.f67504e = bVar;
        this.f67505f = cVar;
        this.f67506g = cVar2;
        this.f67507h = aVar2;
        this.f67508i = aVar3;
        this.f67509j = kVar;
        this.f67510k = iFeatureFlags;
        q0 q0VarA = kotlinx.coroutines.flow.i.a(in.swiggy.android.track.v4.data.trackactions.o.f66784a);
        this.f67511l = q0VarA;
        this.f67512m = kotlinx.coroutines.flow.i.d(q0VarA);
        q0 q0VarA2 = kotlinx.coroutines.flow.i.a(Boolean.FALSE);
        this.n = q0VarA2;
        this.o = kotlinx.coroutines.flow.i.d(q0VarA2);
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.p = mutableLiveData;
        this.q = mutableLiveData;
        MutableLiveData mutableLiveData2 = new MutableLiveData();
        this.r = mutableLiveData2;
        this.s = mutableLiveData2;
        MutableLiveData mutableLiveData3 = new MutableLiveData();
        this.t = mutableLiveData3;
        this.u = mutableLiveData3;
        this.v = "";
        this.w = TrackOrderType.FOOD;
        this.z = p0.c();
        this.C = LazyKt.lazy(new d(this, 1));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public static final Object R3(i iVar, in.swiggy.android.track.v4.data.trackactions.m mVar, ContinuationImpl continuationImpl) {
        TrackActionsFragmentViewModel$updateD2RInstruction$1 trackActionsFragmentViewModel$updateD2RInstruction$1;
        in.swiggy.android.track.v4.data.trackactions.m mVar2;
        Address address;
        String voiceDirectionsUri;
        if (continuationImpl instanceof TrackActionsFragmentViewModel$updateD2RInstruction$1) {
            trackActionsFragmentViewModel$updateD2RInstruction$1 = (TrackActionsFragmentViewModel$updateD2RInstruction$1) continuationImpl;
            int i2 = trackActionsFragmentViewModel$updateD2RInstruction$1.f67358d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                trackActionsFragmentViewModel$updateD2RInstruction$1.f67358d = i2 - Integer.MIN_VALUE;
            } else {
                trackActionsFragmentViewModel$updateD2RInstruction$1 = new TrackActionsFragmentViewModel$updateD2RInstruction$1(iVar, continuationImpl);
            }
        } else {
            trackActionsFragmentViewModel$updateD2RInstruction$1 = new TrackActionsFragmentViewModel$updateD2RInstruction$1(iVar, continuationImpl);
        }
        Object objK = trackActionsFragmentViewModel$updateD2RInstruction$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = trackActionsFragmentViewModel$updateD2RInstruction$1.f67358d;
        if (i3 == 0) {
            kotlin.l.b(objK);
            String str = iVar.y;
            if (str == null || StringsKt.T(str)) {
                return mVar;
            }
            kotlinx.coroutines.flow.g gVarB = iVar.f67506g.b(str);
            trackActionsFragmentViewModel$updateD2RInstruction$1.f67356a = mVar;
            trackActionsFragmentViewModel$updateD2RInstruction$1.f67358d = 1;
            objK = kotlinx.coroutines.flow.i.k(gVarB, trackActionsFragmentViewModel$updateD2RInstruction$1);
            if (objK == coroutineSingletons) {
                return coroutineSingletons;
            }
            mVar2 = mVar;
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mVar2 = trackActionsFragmentViewModel$updateD2RInstruction$1.f67356a;
            kotlin.l.b(objK);
        }
        in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) objK;
        if (!(fVar instanceof in.swiggy.android.tejas.h) || (address = (Address) ((in.swiggy.android.tejas.commons.api.models.a) ((in.swiggy.android.tejas.h) fVar).c()).getData()) == null || (voiceDirectionsUri = address.getVoiceDirectionsUri()) == null || StringsKt.T(voiceDirectionsUri)) {
            return mVar2;
        }
        List<in.swiggy.android.track.v4.data.trackactions.l> list = mVar2.f66752a;
        ArrayList arrayList = new ArrayList(b0.q(list, 10));
        for (in.swiggy.android.track.v4.data.trackactions.l jVar : list) {
            if (jVar instanceof in.swiggy.android.track.v4.data.trackactions.j) {
                in.swiggy.android.track.v4.data.trackactions.j jVar2 = (in.swiggy.android.track.v4.data.trackactions.j) jVar;
                List<in.swiggy.android.track.v4.data.trackactions.e> list2 = jVar2.f66747e;
                ArrayList arrayList2 = new ArrayList(b0.q(list2, 10));
                for (in.swiggy.android.track.v4.data.trackactions.e eVar : list2) {
                    Function0 function0 = eVar.f66721h;
                    if (function0 != null) {
                        String str2 = eVar.f66715a;
                        String str3 = eVar.b;
                        String str4 = eVar.f66716c;
                        String str5 = eVar.f66717d;
                        boolean z = eVar.f66719f;
                        List list3 = eVar.f66720g;
                        Function0 function1 = eVar.f66722i;
                        str2.getClass();
                        str5.getClass();
                        list3.getClass();
                        eVar = new in.swiggy.android.track.v4.data.trackactions.e(str2, str3, str4, str5, true, z, list3, function0, function1);
                    }
                    arrayList2.add(eVar);
                }
                List listS0 = CollectionsKt.s0(new in.swiggy.android.feature.address.a(17), arrayList2);
                String str6 = jVar2.f66744a;
                String str7 = jVar2.b;
                String str8 = jVar2.f66745c;
                List list4 = jVar2.f66746d;
                String str9 = jVar2.f66748f;
                Function0 function2 = jVar2.f66749g;
                str7.getClass();
                str8.getClass();
                listS0.getClass();
                jVar = new in.swiggy.android.track.v4.data.trackactions.j(str6, str7, str8, list4, listS0, str9, function2);
            }
            arrayList.add(jVar);
        }
        return new in.swiggy.android.track.v4.data.trackactions.m(arrayList);
    }

    public static in.swiggy.android.track.v4.data.trackactions.i W3(StylizedText stylizedText) {
        if (stylizedText == null || stylizedText.getBody().length() == 0) {
            return null;
        }
        String string = StringsKt.u0(stylizedText.getBody()).toString();
        String highlight_pre_string = stylizedText.getHighlight_pre_string();
        if (highlight_pre_string.length() > 0 && x.x(string, highlight_pre_string, false)) {
            String strSubstring = string.substring(highlight_pre_string.length());
            if (strSubstring.length() > 0) {
                strSubstring = Character.toUpperCase(strSubstring.charAt(0)) + strSubstring.substring(1);
            }
            string = highlight_pre_string.concat(strSubstring);
        } else if (string.length() > 0) {
            string = Character.toUpperCase(string.charAt(0)) + string.substring(1);
        }
        return new in.swiggy.android.track.v4.data.trackactions.i(string, stylizedText.getHighlight_pre_string(), stylizedText.getHighlight_post_string(), stylizedText.getHighlighted_text_colour(), stylizedText.getNormal_text_colour());
    }

    public final void S3() {
        q0 q0Var = this.f67511l;
        q0Var.getClass();
        q0Var.l(null, in.swiggy.android.track.v4.data.trackactions.o.f66784a);
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new TrackActionsFragmentViewModel$fetchTrackActions$$inlined$ioScope$1(this, null), 2);
    }

    public final void T3(Map map) {
        map.getClass();
        q0 q0Var = this.n;
        if (((Boolean) q0Var.getValue()).booleanValue()) {
            return;
        }
        String str = this.v;
        in.swiggy.android.analytics.interfaces.a aVar = this.f67508i;
        aVar.d(aVar.f(9999, "order_info_and_instructions", "click-save-delivery-instructions", str, "-"));
        Set setKeySet = this.z.keySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            String str2 = (String) obj;
            Boolean bool = (Boolean) map.get(str2);
            if (bool != null ? bool.booleanValue() : Intrinsics.e(this.z.get(str2), Boolean.TRUE)) {
                arrayList.add(obj);
            }
        }
        Boolean bool2 = Boolean.TRUE;
        q0Var.getClass();
        q0Var.l(null, bool2);
        kotlinx.coroutines.flow.i.o(new kotlinx.coroutines.flow.q(this.f67507h.b(new in.swiggy.android.tejas.deliveryInstructions.e(this.v, new in.swiggy.android.tejas.deliveryInstructions.c(arrayList, Boolean.FALSE, null, null, null, null, null, 124), "delivery_instructions")), new TrackActionsFragmentViewModel$saveInstructions$1(this, null), 3), ViewModelKt.getViewModelScope(this));
    }

    public final void U3() {
        q0 q0Var = this.f67511l;
        q0Var.getClass();
        q0Var.l(null, in.swiggy.android.track.v4.data.trackactions.o.f66784a);
        kotlinx.coroutines.flow.i.o(new kotlinx.coroutines.flow.q(this.f67507h.b(new in.swiggy.android.tejas.deliveryInstructions.e(this.v, new in.swiggy.android.tejas.deliveryInstructions.c(null, Boolean.TRUE, null, null, null, null, null, 124), "delivery_instructions")), new TrackActionsFragmentViewModel$saveUpdatedD2R$1(this, null), 3), ViewModelKt.getViewModelScope(this));
    }

    public final void V3(String str) {
        String str2 = this.v;
        in.swiggy.android.analytics.interfaces.a aVar = this.f67508i;
        aVar.a(aVar.f(9999, "order_info_and_instructions", str, str2, "-"));
    }
}
