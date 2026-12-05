package in.swiggy.android.services;

import android.content.Context;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.appevents.j;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commonsFeature.utils.FloatyOrderType;
import in.swiggy.android.dagger.w1;
import in.swiggy.android.feature.chatbubble.v2.FloatingBubbleServiceV2;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import kotlin.text.StringsKt;
import kotlinx.coroutines.n;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lin/swiggy/android/services/ChatBubbleServiceV2;", "Lin/swiggy/android/feature/chatbubble/v2/FloatingBubbleServiceV2;", "<init>", "()V", "org/slf4j/helpers/g", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class ChatBubbleServiceV2 extends FloatingBubbleServiceV2 {
    public static final /* synthetic */ int w = 0;
    public in.swiggy.android.analytics.interfaces.a p;
    public in.swiggy.android.feature.chatbubble.v2.manager.f q;
    public in.swiggy.android.commons.utils.a r;
    public in.swiggy.android.feature.chatbubble.v2.manager.d s;
    public IFeatureFlags t;
    public in.swiggy.android.commonsFeature.floatingbubble.a u;
    public long v;

    /* JADX INFO: renamed from: in.swiggy.android.services.ChatBubbleServiceV2$onCreate$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Unit> {
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() throws JSONException {
            ((ChatBubbleServiceV2) this.receiver).c();
            return Unit.f87273a;
        }
    }

    @Override // in.swiggy.android.feature.chatbubble.v2.FloatingBubbleServiceV2
    public final void c() throws JSONException {
        in.swiggy.android.commonsFeature.floatingbubble.a aVar = this.u;
        if (aVar == null) {
            return;
        }
        String str = aVar.f32049c;
        if (str == null) {
            str = "";
        }
        int i2 = aVar.b;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("ConversationID", str);
        jSONObject.put("unread_message_count", i2);
        String string = JSONObjectInstrumentation.toString(jSONObject);
        string.getClass();
        in.swiggy.android.analytics.interfaces.a aVar2 = this.p;
        if (aVar2 == null) {
            Intrinsics.l("eventHandler");
            throw null;
        }
        in.swiggy.android.analytics.gtm.c cVarF = aVar2.f(9999, "floating-chat", "floating-chat-notification", "-", string);
        in.swiggy.android.analytics.interfaces.a aVar3 = this.p;
        if (aVar3 != null) {
            aVar3.a(cVarF);
        } else {
            Intrinsics.l("eventHandler");
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0050  */
    public final in.swiggy.android.commonsFeature.floatingbubble.a e(List list) {
        Object next;
        long j2;
        String strI;
        boolean z;
        FloatyOrderType floatyOrderType;
        in.swiggy.android.tejas.feature.chathead.models.v2.g gVarF;
        boolean z2;
        String lowerCase;
        String string;
        in.swiggy.android.tejas.feature.chathead.models.v2.f fVar = (in.swiggy.android.tejas.feature.chathead.models.v2.f) CollectionsKt.firstOrNull(list);
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            in.swiggy.android.tejas.feature.chathead.models.v2.f fVar2 = (in.swiggy.android.tejas.feature.chathead.models.v2.f) next;
            Integer numJ = fVar2.j();
            if ((numJ != null ? numJ.intValue() : 0) <= 0) {
                z2 = false;
            } else {
                String strG = fVar2.g();
                if (strG == null || (string = StringsKt.u0(strG).toString()) == null) {
                    lowerCase = null;
                } else {
                    lowerCase = string.toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                }
                if (Intrinsics.e(lowerCase, "high")) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
        } while (!z2);
        in.swiggy.android.tejas.feature.chathead.models.v2.f fVar3 = (in.swiggy.android.tejas.feature.chathead.models.v2.f) next;
        if (fVar3 != null) {
            j2 = this.v + 1;
            this.v = j2;
        } else {
            j2 = 0;
        }
        in.swiggy.android.commonsFeature.floatingbubble.a aVar = new in.swiggy.android.commonsFeature.floatingbubble.a();
        in.swiggy.android.analytics.interfaces.a aVar2 = this.p;
        if (aVar2 == null) {
            Intrinsics.l("eventHandler");
            throw null;
        }
        aVar.f32052f = aVar2;
        Context applicationContext = getApplicationContext();
        applicationContext.getClass();
        aVar.f32051e = applicationContext;
        aVar.f32056j = true;
        aVar.f32048a = list.size();
        if (this.q == null) {
            Intrinsics.l("chatConversationsManager");
            throw null;
        }
        Iterator it2 = list.iterator();
        int iIntValue = 0;
        while (it2.hasNext()) {
            Integer numJ2 = ((in.swiggy.android.tejas.feature.chathead.models.v2.f) it2.next()).j();
            iIntValue += numJ2 != null ? numJ2.intValue() : 0;
        }
        aVar.b = iIntValue;
        String strD = fVar != null ? fVar.d() : null;
        if (strD == null) {
            strD = "";
        }
        aVar.f32053g = strD;
        String strC = fVar != null ? fVar.c() : null;
        if (strC == null) {
            strC = "";
        }
        aVar.f32049c = strC;
        if (fVar == null || (gVarF = fVar.f()) == null || (strI = gVarF.getText()) == null) {
            strI = fVar != null ? fVar.i() : null;
            if (strI == null) {
                strI = "";
            }
        }
        aVar.f32054h = strI;
        in.swiggy.android.feature.chatbubble.v2.manager.f fVar4 = this.q;
        if (fVar4 == null) {
            Intrinsics.l("chatConversationsManager");
            throw null;
        }
        aVar.f32055i = fVar4.f47923d;
        aVar.o = fVar3 != null ? fVar3.g() : null;
        aVar.p = j2;
        try {
            k kVar = Result.b;
            z = in.swiggy.android.feature.logout.a.F(a()).getInt("X_POS_V2", 0) >= this.f47879i.x / 2;
        } catch (Throwable th) {
            k kVar2 = Result.b;
            new Result.Failure(th);
        }
        aVar.f32058l = z;
        aVar.f32059m = false;
        IFeatureFlags iFeatureFlags = this.t;
        if (iFeatureFlags != null) {
            aVar.n = j.O(iFeatureFlags.getValue("is_hardware_render_enabled_decx"), j.O("true", false));
        }
        if (list.size() == 1) {
            int i2 = in.swiggy.android.feature.chatbubble.v2.util.b.f47960d;
            String strH = fVar != null ? fVar.h() : null;
            FloatyOrderType floatyOrderTypeB = in.swiggy.android.feature.chatbubble.v2.util.b.b(strH != null ? strH : "");
            floatyOrderTypeB.getClass();
            aVar.f32057k = floatyOrderTypeB;
            aVar.f32050d = fVar != null ? fVar.b() : null;
        } else {
            in.swiggy.android.commons.utils.a aVar3 = this.r;
            if (aVar3 == null) {
                Intrinsics.l("appBuildDetails");
                throw null;
            }
            AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) aVar3).a();
            int i3 = in.swiggy.android.feature.chatbubble.v2.util.b.f47960d;
            appTypeA.getClass();
            int[] iArr = in.swiggy.android.feature.chatbubble.v2.util.a.b;
            int i4 = iArr[appTypeA.ordinal()];
            if (i4 == 1) {
                floatyOrderType = FloatyOrderType.FOOD;
            } else if (i4 != 2) {
                floatyOrderType = i4 != 3 ? FloatyOrderType.DEFAULT : FloatyOrderType.TOING;
            } else {
                floatyOrderType = FloatyOrderType.INSTAMART;
            }
            floatyOrderType.getClass();
            aVar.f32057k = floatyOrderType;
            int i5 = iArr[appTypeA.ordinal()];
            String str = "https://media-assets.swiggy.com/android/static-assets/images/multichat_decx_v2.png";
            if (i5 != 1) {
                if (i5 == 2) {
                    str = "https://media-assets.swiggy.com/android/static-assets/images/im_multichat_decx_v2.png";
                } else if (i5 == 3) {
                    str = "https://toing-media-assets.swiggy.com/android/static-assets/images/toing_mulitchat_decx_v2.png";
                }
            }
            aVar.f32050d = str;
        }
        return aVar;
    }

    @Override // in.swiggy.android.feature.chatbubble.v2.FloatingBubbleServiceV2, androidx.lifecycle.LifecycleService, android.app.Service
    public final void onCreate() {
        Context applicationContext = getApplicationContext();
        applicationContext.getClass();
        w1 w1Var = (w1) ((SwiggyApplication) ((CommonAppApplication) applicationContext)).u();
        this.p = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        this.q = (in.swiggy.android.feature.chatbubble.v2.manager.f) w1Var.z7.get();
        this.r = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
        this.s = (in.swiggy.android.feature.chatbubble.v2.manager.d) w1Var.y7.get();
        this.t = (IFeatureFlags) w1Var.f40463h.get();
        in.swiggy.android.feature.chatbubble.v2.manager.b bVar = in.swiggy.android.feature.chatbubble.v2.manager.b.f47904a;
        in.swiggy.android.feature.chatbubble.v2.manager.b.q = new AnonymousClass1(0, this, ChatBubbleServiceV2.class, "sendChatBubbleImpressionEvent", "sendChatBubbleImpressionEvent()V", 0);
        super.onCreate();
        n.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new ChatBubbleServiceV2$observeConversationChanges$1(this, null), 3);
    }

    @Override // in.swiggy.android.feature.chatbubble.v2.FloatingBubbleServiceV2, androidx.lifecycle.LifecycleService, android.app.Service
    public final void onDestroy() {
        in.swiggy.android.feature.chatbubble.v2.manager.b.q = null;
        in.swiggy.android.feature.chatbubble.v2.manager.d dVar = this.s;
        if (dVar == null) {
            Intrinsics.l("chatBubbleSoundManager");
            throw null;
        }
        dVar.a();
        super.onDestroy();
    }
}
