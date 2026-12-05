package in.swiggy.dls.componentkit.orderitemcard.ui;

import android.content.Context;
import androidx.compose.ui.semantics.b0;
import androidx.compose.ui.semantics.y;
import com.facebook.appevents.j;
import com.facebook.internal.x;
import com.google.android.exoplayer2.ui.StyledPlayerView;
import com.google.mlkit.genai.common.GenAiException;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.commons.utils.imageutil.g;
import in.swiggy.dls.componentkit.orderitemcard.models.e;
import in.swiggy.dls.componentkit.orderitemcard.models.k;
import in.swiggy.dls.componentkit.orderitemcard.models.l;
import in.swiggy.dls.do_component_kit.balanceSummaryWidget.ui.BalanceSummaryWidget;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.BuyDealGuestCountWidget;
import in.swiggy.grouporder.states.t;
import in.swiggy.swiggylytics.core.eventHandler.CommonEventTable;
import in.swiggy.swiggylytics.core.models.enums.CustomEventType;
import io.ktor.client.plugins.m;
import io.ktor.utils.io.s;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.collections.i;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.f;
import kotlinx.coroutines.h1;
import kotlinx.coroutines.n;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.w1;
import kotlinx.datetime.internal.format.o;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.h;
import kotlinx.serialization.internal.q1;
import kotlinx.serialization.internal.z1;
import okhttp3.ResponseBody;
import okhttp3.internal.cache.DiskLruCache;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class c implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f81412a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c(int i2, Object obj, Object obj2) {
        this.f81412a = i2;
        this.b = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        SerialDescriptor descriptor;
        int i2 = this.f81412a;
        annotations = null;
        List annotations = null;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                l lVar = (l) obj2;
                b0 b0Var = (b0) obj;
                b0Var.getClass();
                y.h(b0Var, lVar.f81398a + ", quantity " + ((int) lVar.b));
                return Unit.f87273a;
            case 1:
                b0 b0Var2 = (b0) obj;
                b0Var2.getClass();
                y.h(b0Var2, ((k) obj2).f81394j);
                return Unit.f87273a;
            case 2:
                b0 b0Var3 = (b0) obj;
                b0Var3.getClass();
                y.h(b0Var3, ((in.swiggy.dls.componentkit.orderitemcard.models.b) obj2).f81365a);
                return Unit.f87273a;
            case 3:
                b0 b0Var4 = (b0) obj;
                b0Var4.getClass();
                y.h(b0Var4, ((e) obj2).f81374a);
                return Unit.f87273a;
            case 4:
                Integer num = (Integer) obj;
                num.getClass();
                Function1 function1 = ((BalanceSummaryWidget) obj2).f82370d;
                if (function1 != null) {
                    function1.invoke(num);
                }
                return Unit.f87273a;
            case 5:
                in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar = (in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a) obj2;
                int iIntValue = ((Integer) obj).intValue();
                int i3 = BuyDealGuestCountWidget.f82597d;
                aVar.f82500g = iIntValue;
                in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.i(aVar);
                return Unit.f87273a;
            case 6:
                ((List) obj).getClass();
                ((in.swiggy.android.fragments.outletTiming.a) obj2).h();
                return Unit.f87273a;
            case 7:
                t tVar = (t) obj2;
                Context context = (Context) obj;
                context.getClass();
                StyledPlayerView styledPlayerView = new StyledPlayerView(context);
                tVar.f84587f.c(styledPlayerView, tVar.f84586e, g.s(tVar.f84583a, context, tVar.b, tVar.f84584c, false, null, false, 112), tVar.f84583a);
                styledPlayerView.setShowVrButton(false);
                styledPlayerView.setShowNextButton(false);
                styledPlayerView.setShowPreviousButton(false);
                styledPlayerView.setShowRewindButton(false);
                styledPlayerView.setShowFastForwardButton(false);
                styledPlayerView.setShowShuffleButton(false);
                styledPlayerView.setUseController(false);
                styledPlayerView.setResizeMode(1);
                return styledPlayerView;
            case 8:
                ((in.swiggy.matchhours.viewmodel.b) obj2).p(((Boolean) obj).booleanValue());
                return Unit.f87273a;
            case 9:
                CustomEventType customEventType = (CustomEventType) obj2;
                androidx.sqlite.a aVar2 = (androidx.sqlite.a) obj;
                aVar2.getClass();
                androidx.sqlite.c cVarU1 = aVar2.u1("SELECT * FROM common_event WHERE is_in_memory=1 AND event_type = ?");
                try {
                    customEventType.getClass();
                    cVarU1.y(1, customEventType.name());
                    int iS = com.facebook.appevents.internal.e.s(cVarU1, "uid");
                    int iS2 = com.facebook.appevents.internal.e.s(cVarU1, "event_id");
                    int iS3 = com.facebook.appevents.internal.e.s(cVarU1, "uuid");
                    int iS4 = com.facebook.appevents.internal.e.s(cVarU1, "postable_data");
                    int iS5 = com.facebook.appevents.internal.e.s(cVarU1, "event_type");
                    int iS6 = com.facebook.appevents.internal.e.s(cVarU1, "screen_name");
                    int iS7 = com.facebook.appevents.internal.e.s(cVarU1, "object_name");
                    int iS8 = com.facebook.appevents.internal.e.s(cVarU1, "time_stamp");
                    int iS9 = com.facebook.appevents.internal.e.s(cVarU1, "is_orphan");
                    int iS10 = com.facebook.appevents.internal.e.s(cVarU1, "is_in_memory");
                    int iS11 = com.facebook.appevents.internal.e.s(cVarU1, "param_1");
                    int iS12 = com.facebook.appevents.internal.e.s(cVarU1, "param_2");
                    ArrayList arrayList = new ArrayList();
                    while (cVarU1.s1()) {
                        int i4 = (int) cVarU1.getLong(iS);
                        String strR0 = cVarU1.isNull(iS2) ? null : cVarU1.R0(iS2);
                        String strR1 = cVarU1.isNull(iS3) ? null : cVarU1.R0(iS3);
                        String strR2 = cVarU1.isNull(iS4) ? null : cVarU1.R0(iS4);
                        String strR3 = cVarU1.isNull(iS5) ? null : cVarU1.R0(iS5);
                        int i5 = iS2;
                        arrayList.add(new CommonEventTable(i4, strR0, strR1, strR2, strR3 == null ? null : CustomEventType.valueOf(strR3), cVarU1.isNull(iS6) ? null : cVarU1.R0(iS6), cVarU1.isNull(iS7) ? null : cVarU1.R0(iS7), cVarU1.getLong(iS8), ((int) cVarU1.getLong(iS9)) != 0, ((int) cVarU1.getLong(iS10)) != 0, cVarU1.isNull(iS11) ? null : cVarU1.R0(iS11), cVarU1.isNull(iS12) ? null : cVarU1.R0(iS12)));
                        iS2 = i5;
                        break;
                    }
                    return arrayList;
                } finally {
                    cVarU1.close();
                }
            case 10:
                io.ktor.client.engine.okhttp.c cVar = (io.ktor.client.engine.okhttp.c) obj2;
                Throwable th = (Throwable) obj;
                if (io.ktor.client.engine.c.f85840d.decrementAndGet(cVar) <= 0) {
                    if (th == null) {
                        cVar.close();
                    } else {
                        CancellationException cancellationExceptionA = th instanceof CancellationException ? (CancellationException) th : null;
                        if (cancellationExceptionA == null) {
                            cancellationExceptionA = f.a("Client scope is canceled", th);
                        }
                        n.h(cVar, cancellationExceptionA);
                    }
                }
                return Unit.f87273a;
            case 11:
                m mVar = (m) obj2;
                io.ktor.client.a aVar3 = (io.ktor.client.a) obj;
                aVar3.getClass();
                io.ktor.util.e eVar = (io.ktor.util.e) aVar3.f85797h.a(io.ktor.client.plugins.n.f86029a, new in.swiggy.klytics.transformer.b(21));
                Object obj3 = ((LinkedHashMap) aVar3.f85799j.f85803d).get(mVar.getKey());
                obj3.getClass();
                Object objA = mVar.A((Function1) obj3);
                mVar.c(objA, aVar3);
                eVar.e(mVar.getKey(), objA);
                return Unit.f87273a;
            case 12:
                io.ktor.client.a aVar4 = (io.ktor.client.a) obj2;
                if (((Throwable) obj) != null) {
                    aVar4.f85798i.Z(io.ktor.client.utils.a.f86102e);
                }
                return Unit.f87273a;
            case 13:
                ((ResponseBody) obj2).close();
                return Unit.f87273a;
            case 14:
                ((h1) obj2).i0();
                return Unit.f87273a;
            case 15:
                w1 w1Var = (w1) obj2;
                Throwable th2 = (Throwable) obj;
                org.slf4j.b bVar = io.ktor.client.plugins.t.f86038a;
                if (th2 != null) {
                    bVar.e("Cancelling request because engine Job failed with error: " + th2);
                    w1Var.e(f.a("Engine failed", th2));
                } else {
                    bVar.e("Cancelling request because engine Job completed");
                    w1Var.i0();
                }
                return Unit.f87273a;
            case 16:
                ((q0) obj2).dispose();
                return Unit.f87273a;
            case 17:
                StringBuilder sb = (StringBuilder) obj2;
                Byte b = (Byte) obj;
                byte bByteValue = b.byteValue();
                if (bByteValue == 32) {
                    sb.append("%20");
                } else if (io.ktor.http.a.f86120a.contains(b) || io.ktor.http.a.f86121c.contains(b)) {
                    sb.append((char) bByteValue);
                } else {
                    sb.append(io.ktor.http.a.g(bByteValue));
                }
                return Unit.f87273a;
            case 18:
                io.ktor.utils.io.jvm.javaio.b bVar2 = (io.ktor.utils.io.jvm.javaio.b) obj2;
                Throwable th3 = (Throwable) obj;
                if (th3 != null) {
                    CancellationException cancellationExceptionA2 = th3 instanceof CancellationException ? (CancellationException) th3 : null;
                    if (cancellationExceptionA2 == null) {
                        String message = th3.getMessage();
                        if (message == null) {
                            message = "Channel was cancelled";
                        }
                        cancellationExceptionA2 = f.a(message, th3);
                    }
                    if (bVar2.f86406c == null) {
                        bVar2.f86406c = new s(cancellationExceptionA2);
                        bVar2.b.close();
                    }
                }
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return obj == ((kotlin.collections.a) obj2) ? "(this Collection)" : String.valueOf(obj);
            case 20:
                i iVar = (i) obj2;
                Map.Entry entry = (Map.Entry) obj;
                kotlin.collections.g gVar = i.f87339c;
                entry.getClass();
                StringBuilder sb2 = new StringBuilder();
                Object key = entry.getKey();
                sb2.append(key == iVar ? "(this Map)" : String.valueOf(key));
                sb2.append('=');
                Object value = entry.getValue();
                sb2.append(value != iVar ? String.valueOf(value) : "(this Map)");
                return sb2.toString();
            case 21:
                ((kotlinx.coroutines.sync.c) obj2).e(null);
                return Unit.f87273a;
            case 22:
                for (kotlinx.datetime.internal.format.n nVar : ((o) obj2).f88373c) {
                    nVar.f88371a.b(obj, nVar.b);
                }
                return Unit.f87273a;
            case 23:
                kotlinx.serialization.descriptors.a aVar5 = (kotlinx.serialization.descriptors.a) obj;
                aVar5.getClass();
                KSerializer kSerializer = ((kotlinx.serialization.a) obj2).b;
                if (kSerializer != null && (descriptor = kSerializer.getDescriptor()) != null) {
                    annotations = descriptor.getAnnotations();
                }
                if (annotations == null) {
                    annotations = EmptyList.f87280a;
                }
                annotations.getClass();
                aVar5.b = annotations;
                return Unit.f87273a;
            case 24:
                kotlinx.serialization.d dVar = (kotlinx.serialization.d) obj2;
                kotlinx.serialization.descriptors.a aVar6 = (kotlinx.serialization.descriptors.a) obj;
                aVar6.getClass();
                j.V(kotlin.jvm.internal.t.f87459a);
                q1 q1Var = z1.b;
                EmptyList emptyList = EmptyList.f87280a;
                aVar6.a("type", q1Var, emptyList);
                aVar6.a("value", x.w("kotlinx.serialization.Polymorphic<" + ((kotlin.jvm.internal.f) dVar.f88464a).f() + '>', h.b, new SerialDescriptor[0]), emptyList);
                List list = dVar.b;
                list.getClass();
                aVar6.b = list;
                return Unit.f87273a;
            case 25:
                SerialDescriptor serialDescriptor = (SerialDescriptor) obj2;
                int iIntValue2 = ((Integer) obj).intValue();
                return serialDescriptor.f(iIntValue2) + ComposeSessionReplayConstants.Formats.COLON_SPACE + serialDescriptor.h(iIntValue2).i();
            case 26:
                kotlinx.serialization.a aVar7 = (kotlinx.serialization.a) obj2;
                kotlinx.serialization.descriptors.a aVar8 = (kotlinx.serialization.descriptors.a) obj;
                aVar8.getClass();
                SerialDescriptor descriptor2 = aVar7.b.getDescriptor();
                EmptyList emptyList2 = EmptyList.f87280a;
                aVar8.a("first", descriptor2, emptyList2);
                aVar8.a("second", ((KSerializer) aVar7.f88461c).getDescriptor(), emptyList2);
                aVar8.a("third", ((KSerializer) aVar7.f88462d).getDescriptor(), emptyList2);
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                KSerializer kSerializer2 = (KSerializer) obj2;
                ((List) obj).getClass();
                return kSerializer2;
            default:
                return DiskLruCache.newJournalWriter$lambda$0((DiskLruCache) obj2, (IOException) obj);
        }
    }

    public /* synthetic */ c(Object obj, int i2) {
        this.f81412a = i2;
        this.b = obj;
    }

    public /* synthetic */ c(Object obj, Object obj2, boolean z, int i2) {
        this.f81412a = i2;
        this.b = obj;
    }
}
