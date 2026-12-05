package io.ktor.client.engine;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Constants;
import io.ktor.client.plugins.u;
import io.ktor.client.plugins.y;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.format.e0;
import kotlinx.datetime.internal.format.r;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class i implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f85845a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i(Object obj, int i2) {
        this.f85845a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f85845a;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                io.ktor.client.engine.okhttp.d dVar = (io.ktor.client.engine.okhttp.d) obj3;
                String str = (String) obj;
                List list = (List) obj2;
                str.getClass();
                list.getClass();
                if (Constants.Network.CONTENT_LENGTH_HEADER.equals(str)) {
                    return Unit.f87273a;
                }
                if (Constants.Network.CONTENT_TYPE_HEADER.equals(str)) {
                    return Unit.f87273a;
                }
                if (j.f85846a.contains(str)) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        dVar.invoke(str, (String) it.next());
                    }
                } else {
                    dVar.invoke(str, CollectionsKt.b0(list, "Cookie".equals(str) ? ComposeSessionReplayConstants.Formats.SEMICOLON_SPACE : ",", null, null, null, 62));
                }
                return Unit.f87273a;
            case 1:
                y yVar = (y) obj;
                Integer num = (Integer) obj2;
                num.getClass();
                yVar.getClass();
                return Long.valueOf(Math.max(((Number) ((u) obj3).invoke(yVar, num)).longValue(), 0L));
            case 2:
                String str2 = (String) obj;
                List list2 = (List) obj2;
                str2.getClass();
                list2.getClass();
                ((io.ktor.http.y) obj3).f86239i.b(str2, list2);
                return Unit.f87273a;
            default:
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                for (e0 e0Var : ((r) obj3).b) {
                    e0Var.f88307a.b(obj, Boolean.valueOf(zBooleanValue != Intrinsics.e(e0Var.f88307a.f88397a.get(obj), Boolean.TRUE)));
                }
                return Unit.f87273a;
        }
    }
}
