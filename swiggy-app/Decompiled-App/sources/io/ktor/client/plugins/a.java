package io.ktor.client.plugins;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.r0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f85969a;

    public /* synthetic */ a(io.ktor.client.c cVar) {
        this.f85969a = 1;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:31:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:36:0x00df  */
    /* JADX WARN: Code duplicated, block: B:38:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:43:0x0109  */
    /* JADX WARN: Code duplicated, block: B:45:0x0121  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x00cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x0169 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:? A[LOOP:4: B:29:0x00b7->B:88:?, LOOP_END, SYNTHETIC] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Set setKeySet;
        Iterator it;
        String string;
        StringBuilder sb;
        double d2;
        switch (this.f85969a) {
            case 0:
                io.ktor.client.plugins.api.b bVar = (io.ktor.client.plugins.api.b) obj;
                bVar.getClass();
                bVar.a(h0.f86013c, new BodyProgressKt$BodyProgress$1$1(3, null));
                bVar.a(h0.b, new BodyProgressKt$BodyProgress$1$2(2, null));
                return Unit.f87273a;
            case 1:
                j jVar = (j) obj;
                jVar.getClass();
                jVar.f86023c = false;
                jVar.f86022a.add(new DefaultResponseValidationKt$addDefaultResponseValidation$1$1(2, null));
                return Unit.f87273a;
            case 2:
                io.ktor.client.plugins.api.b bVar2 = (io.ktor.client.plugins.api.b) obj;
                bVar2.getClass();
                bVar2.f85979a.f85796g.f(io.ktor.client.statement.b.f86088g, new DoubleReceivePluginKt$SaveBody$1$1(3, null));
                return Unit.f87273a;
            case 3:
                io.ktor.client.plugins.api.b bVar3 = (io.ktor.client.plugins.api.b) obj;
                bVar3.getClass();
                j jVar2 = (j) bVar3.b;
                List listN0 = CollectionsKt.n0(jVar2.f86022a);
                List listN1 = CollectionsKt.n0(jVar2.b);
                bVar3.a(io.ktor.client.plugins.api.g.f85990c, new HttpCallValidatorKt$HttpCallValidator$2$1(jVar2.f86023c, null));
                bVar3.a(io.ktor.client.plugins.api.g.b, new HttpCallValidatorKt$HttpCallValidator$2$2(listN0, null));
                bVar3.a(h0.f86016f, new HttpCallValidatorKt$HttpCallValidator$2$3(listN1, null));
                bVar3.a(h0.f86014d, new HttpCallValidatorKt$HttpCallValidator$2$4(listN1, null));
                return Unit.f87273a;
            case 4:
                io.ktor.client.plugins.api.b bVar4 = (io.ktor.client.plugins.api.b) obj;
                bVar4.getClass();
                o oVar = (o) bVar4.b;
                List<Pair> listS0 = CollectionsKt.s0(new p(1), r0.u(oVar.b));
                Charset charset = oVar.f86031c;
                LinkedHashMap linkedHashMap = oVar.b;
                LinkedHashSet linkedHashSet = oVar.f86030a;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : linkedHashSet) {
                    if (!linkedHashMap.containsKey((Charset) obj2)) {
                        arrayList.add(obj2);
                    }
                }
                List<Charset> listS1 = CollectionsKt.s0(new p(0), arrayList);
                if (linkedHashSet.isEmpty()) {
                    setKeySet = linkedHashMap.keySet();
                    if ((setKeySet instanceof Collection) || !setKeySet.isEmpty()) {
                        it = setKeySet.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (!Intrinsics.e((Charset) it.next(), Charsets.UTF_8)) {
                                    sb = new StringBuilder();
                                    for (Charset charset2 : listS1) {
                                        if (sb.length() > 0) {
                                            sb.append(",");
                                        }
                                        charset2.getClass();
                                        String strName = charset2.name();
                                        strName.getClass();
                                        sb.append(strName);
                                    }
                                    for (Pair pair : listS0) {
                                        Charset charset3 = (Charset) pair.f87263a;
                                        float fFloatValue = ((Number) pair.b).floatValue();
                                        if (sb.length() > 0) {
                                            sb.append(",");
                                        }
                                        d2 = fFloatValue;
                                        if (FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE <= d2 || d2 > 1.0d) {
                                            defpackage.e.f("Check failed.");
                                            return null;
                                        }
                                        double dB = ((double) kotlin.math.c.b(100.0f * fFloatValue)) / 100.0d;
                                        StringBuilder sb2 = new StringBuilder();
                                        charset3.getClass();
                                        String strName2 = charset3.name();
                                        strName2.getClass();
                                        sb2.append(strName2);
                                        sb2.append(";q=");
                                        sb2.append(dB);
                                        sb.append(sb2.toString());
                                    }
                                    string = sb.toString();
                                }
                            }
                        }
                    }
                    string = null;
                } else {
                    Iterator it2 = linkedHashSet.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            setKeySet = linkedHashMap.keySet();
                            if (setKeySet instanceof Collection) {
                                it = setKeySet.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (!Intrinsics.e((Charset) it.next(), Charsets.UTF_8)) {
                                        }
                                    }
                                }
                            } else {
                                it = setKeySet.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (!Intrinsics.e((Charset) it.next(), Charsets.UTF_8)) {
                                        }
                                    }
                                }
                            }
                            string = null;
                        } else if (!Intrinsics.e((Charset) it2.next(), Charsets.UTF_8)) {
                        }
                        sb = new StringBuilder();
                        while (r4.hasNext()) {
                            if (sb.length() > 0) {
                                sb.append(",");
                            }
                            charset2.getClass();
                            String strName3 = charset2.name();
                            strName3.getClass();
                            sb.append(strName3);
                        }
                        while (r4.hasNext()) {
                            Charset charset4 = (Charset) pair.f87263a;
                            float fFloatValue2 = ((Number) pair.b).floatValue();
                            if (sb.length() > 0) {
                                sb.append(",");
                            }
                            d2 = fFloatValue2;
                            if (FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE <= d2) {
                            }
                            defpackage.e.f("Check failed.");
                            return null;
                        }
                        string = sb.toString();
                    }
                }
                Charset charset5 = (Charset) CollectionsKt.firstOrNull(listS1);
                if (charset5 == null) {
                    Pair pair2 = (Pair) CollectionsKt.firstOrNull(listS0);
                    charset5 = pair2 != null ? (Charset) pair2.f87263a : null;
                    if (charset5 == null) {
                        charset5 = Charsets.UTF_8;
                    }
                }
                bVar4.a(h0.f86015e, new HttpPlainTextKt$HttpPlainText$2$1(string, charset5, null));
                bVar4.a(io.ktor.client.plugins.api.g.f85991d, new HttpPlainTextKt$HttpPlainText$2$2(charset, null));
                return Unit.f87273a;
            case 5:
                io.ktor.client.plugins.api.b bVar5 = (io.ktor.client.plugins.api.b) obj;
                bVar5.getClass();
                ((r) bVar5.b).getClass();
                bVar5.a(io.ktor.client.plugins.api.g.b, new HttpRedirectKt$HttpRedirect$2$1(bVar5, null));
                return Unit.f87273a;
            default:
                io.ktor.client.plugins.api.b bVar6 = (io.ktor.client.plugins.api.b) obj;
                bVar6.getClass();
                bVar6.a(h0.f86017g, new HttpRequestLifecycleKt$HttpRequestLifecycle$1$1(bVar6, null));
                return Unit.f87273a;
        }
    }

    public /* synthetic */ a(int i2) {
        this.f85969a = i2;
    }
}
