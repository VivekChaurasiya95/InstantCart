package com.mixpanel.android.sessionreplay.network;

import android.content.res.Resources;
import android.util.DisplayMetrics;
import com.mixpanel.android.sessionreplay.logging.LogLevel;
import com.mixpanel.android.sessionreplay.models.v;
import defpackage.w;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.z;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.k;
import kotlin.l;
import kotlin.text.Charsets;
import kotlinx.coroutines.d0;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.json.r;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@kotlin.coroutines.jvm.internal.c(c = "com.mixpanel.android.sessionreplay.network.FlushRequest$sendRequest$2", f = "FlushRequest.kt", l = {68}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)Z"}, k = 3, mv = {2, 0, 0})
final class FlushRequest$sendRequest$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Boolean>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f23705a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.mixpanel.android.sessionreplay.utils.e f23706c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlushRequest$sendRequest$2(b bVar, com.mixpanel.android.sessionreplay.utils.e eVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = bVar;
        this.f23706c = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new FlushRequest$sendRequest$2(this.b, this.f23706c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FlushRequest$sendRequest$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:89:0x01ff  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Long lValueOf;
        int i2;
        int i3;
        String strD;
        float f2;
        Object objC;
        boolean z;
        float f3;
        Exception e2;
        String message;
        String string;
        Throwable cause;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = this.f23705a;
        b bVar = this.b;
        if (i4 == 0) {
            l.b(obj);
            if (bVar.d()) {
                ArrayList arrayList = com.mixpanel.android.sessionreplay.logging.a.f23646a;
                com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.WARNING, "Request not allowed due to exponential backoff. Will retry later.");
                return Boolean.FALSE;
            }
            r rVar = com.mixpanel.android.sessionreplay.utils.f.f23833a;
            com.mixpanel.android.sessionreplay.utils.e eVar = this.f23706c;
            List list = eVar.f23828a;
            Iterator it = list.iterator();
            if (it.hasNext()) {
                lValueOf = Long.valueOf(((com.mixpanel.android.sessionreplay.models.i) it.next()).f23679c);
                while (it.hasNext()) {
                    Long lValueOf2 = Long.valueOf(((com.mixpanel.android.sessionreplay.models.i) it.next()).f23679c);
                    if (lValueOf.compareTo(lValueOf2) > 0) {
                        lValueOf = lValueOf2;
                    }
                }
            } else {
                lValueOf = null;
            }
            float fLongValue = lValueOf != null ? lValueOf.longValue() : new Date().getTime();
            try {
                DisplayMetrics displayMetrics = Resources.getSystem().getDisplayMetrics();
                float f4 = displayMetrics.density;
                i2 = displayMetrics.widthPixels;
                if (f4 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    i2 = (int) (i2 / f4);
                }
            } catch (Exception unused) {
                i2 = 0;
            }
            try {
                DisplayMetrics displayMetrics2 = Resources.getSystem().getDisplayMetrics();
                float f5 = displayMetrics2.density;
                int i5 = displayMetrics2.heightPixels;
                i3 = f5 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? i5 : (int) (i5 / f5);
            } catch (Exception unused2) {
                i3 = 0;
            }
            ArrayList arrayListJ0 = CollectionsKt.j0(list, z.c(new com.mixpanel.android.sessionreplay.models.i(4, new v(i2, i3), fLongValue == true ? 1L : 0L)));
            try {
                r rVar2 = com.mixpanel.android.sessionreplay.utils.f.f23833a;
                rVar2.getClass();
                KSerializer kSerializerSerializer = com.mixpanel.android.sessionreplay.models.i.Companion.serializer();
                f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                fLongValue = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                strD = rVar2.d(new kotlinx.serialization.internal.e(kSerializerSerializer, 0), arrayListJ0);
            } catch (Exception e3) {
                System.out.println((Object) w.k("Error serializing JSON: ", e3.getMessage()));
                ArrayList arrayList2 = com.mixpanel.android.sessionreplay.logging.a.f23646a;
                com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.ERROR, w.k("Failed to encode/save JSON: ", e3.getMessage()));
                com.mixpanel.android.sessionreplay.utils.a aVar = com.mixpanel.android.sessionreplay.utils.b.f23823a;
                JSONObject jSONObject = new JSONObject();
                String message2 = e3.getMessage();
                if (message2 == null) {
                    message2 = "Unknown error";
                }
                jSONObject.put("Error", message2);
                com.mixpanel.android.sessionreplay.utils.a.a(aVar, "[SR] Error: Encoding Payload JSON", jSONObject);
                strD = null;
                f2 = fLongValue;
            }
            if (strD == null) {
                return Boolean.FALSE;
            }
            try {
                byte[] bytes = strD.getBytes(Charsets.UTF_8);
                bytes.getClass();
                a aVar2 = new a("https://api-js.mixpanel.com/record", RequestMethod.POST, b.b(bVar, bytes), b.a(bVar, eVar), bVar.f23723e, null);
                c cVar = bVar.b;
                this.f23705a = 1;
                objC = c.c(cVar, aVar2, this);
                if (objC == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } catch (Exception e4) {
                e2 = e4;
                f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                f3 = f2;
                ArrayList arrayList3 = com.mixpanel.android.sessionreplay.logging.a.f23646a;
                com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.ERROR, w.k("Error sending request: ", e2.getMessage()));
                com.mixpanel.android.sessionreplay.utils.a aVar3 = com.mixpanel.android.sessionreplay.utils.b.f23823a;
                JSONObject jSONObject2 = new JSONObject();
                String message3 = e2.getMessage();
                jSONObject2.put("Error", message3 != null ? message3 : "Unknown error");
                com.mixpanel.android.sessionreplay.utils.a.a(aVar3, "[SR] Error: Flush Failed", jSONObject2);
                z = f3;
                return Boolean.valueOf(z);
            }
        } else {
            if (i4 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            try {
                l.b(obj);
                objC = ((Result) obj).f87264a;
            } catch (Exception e5) {
                e2 = e5;
                f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                ArrayList arrayList4 = com.mixpanel.android.sessionreplay.logging.a.f23646a;
                com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.ERROR, w.k("Error sending request: ", e2.getMessage()));
                com.mixpanel.android.sessionreplay.utils.a aVar4 = com.mixpanel.android.sessionreplay.utils.b.f23823a;
                JSONObject jSONObject3 = new JSONObject();
                String message4 = e2.getMessage();
                jSONObject3.put("Error", message4 != null ? message4 : "Unknown error");
                com.mixpanel.android.sessionreplay.utils.a.a(aVar4, "[SR] Error: Flush Failed", jSONObject3);
                z = f3;
                return Boolean.valueOf(z);
            }
        }
        k kVar = Result.b;
        try {
            if (objC instanceof Result.Failure) {
                Throwable thA = Result.a(objC);
                if (thA == null || (message = thA.getMessage()) == null) {
                    message = "Unknown error";
                }
                ArrayList arrayList5 = com.mixpanel.android.sessionreplay.logging.a.f23646a;
                String str = "Error sending request: " + (thA != null ? thA.getCause() : null);
                LogLevel logLevel = LogLevel.ERROR;
                com.mixpanel.android.sessionreplay.logging.a.a(logLevel, str);
                com.mixpanel.android.sessionreplay.logging.a.a(logLevel, "Response message: " + message);
                com.mixpanel.android.sessionreplay.utils.a aVar5 = com.mixpanel.android.sessionreplay.utils.b.f23823a;
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("Error", message);
                if (thA == null || (cause = thA.getCause()) == null || (string = cause.toString()) == null) {
                    string = "Unknown";
                }
                jSONObject4.put("Cause", string);
                com.mixpanel.android.sessionreplay.utils.a.a(aVar5, "[SR] Error: Flush Failed", jSONObject4);
                bVar.f23722d++;
                b.c(bVar);
                z = 0;
            } else {
                bVar.f23722d = 0;
                b.c(bVar);
                try {
                    ArrayList arrayList6 = com.mixpanel.android.sessionreplay.logging.a.f23646a;
                    com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.INFO, "Replay batch was ingested successfully");
                    z = 1;
                } catch (Exception e6) {
                    e2 = e6;
                    f3 = Float.MIN_VALUE;
                    ArrayList arrayList7 = com.mixpanel.android.sessionreplay.logging.a.f23646a;
                    com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.ERROR, w.k("Error sending request: ", e2.getMessage()));
                    com.mixpanel.android.sessionreplay.utils.a aVar6 = com.mixpanel.android.sessionreplay.utils.b.f23823a;
                    JSONObject jSONObject5 = new JSONObject();
                    String message5 = e2.getMessage();
                    jSONObject5.put("Error", message5 != null ? message5 : "Unknown error");
                    com.mixpanel.android.sessionreplay.utils.a.a(aVar6, "[SR] Error: Flush Failed", jSONObject5);
                    z = f3;
                }
            }
        } catch (Exception e7) {
            e2 = e7;
            f3 = f2;
            ArrayList arrayList8 = com.mixpanel.android.sessionreplay.logging.a.f23646a;
            com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.ERROR, w.k("Error sending request: ", e2.getMessage()));
            com.mixpanel.android.sessionreplay.utils.a aVar7 = com.mixpanel.android.sessionreplay.utils.b.f23823a;
            JSONObject jSONObject6 = new JSONObject();
            String message6 = e2.getMessage();
            jSONObject6.put("Error", message6 != null ? message6 : "Unknown error");
            com.mixpanel.android.sessionreplay.utils.a.a(aVar7, "[SR] Error: Flush Failed", jSONObject6);
            z = f3;
            return Boolean.valueOf(z);
        }
        return Boolean.valueOf(z);
    }
}
