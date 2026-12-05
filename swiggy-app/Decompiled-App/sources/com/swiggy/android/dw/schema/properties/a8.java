package com.swiggy.android.dw.schema.properties;

import android.os.Build;
import com.google.mlkit.genai.common.GenAiException;
import com.squareup.wire.ProtoAdapter;
import com.swiggy.gandalf.widgets.v2.CreativeTemplateValue;
import com.swiggy.gandalf.widgets.v2.GroupedCardInfo;
import com.swiggy.gandalf.widgets.v2.SuccessResponse;
import com.swiggy.gandalf.widgets.v2.Tab;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.annotation.Annotation;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.KSerializer;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a8 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26132a;

    public /* synthetic */ a8(int i2) {
        this.f26132a = i2;
    }

    /* JADX WARN: Code duplicated, block: B:97:0x01d0  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.io.BufferedReader] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws Throwable {
        boolean z;
        Throwable th;
        Process processStart;
        Process processExec = null;
        line = 0;
        line = 0;
        ?? r1 = 0;
        ?? line = 0;
        boolean z2 = true;
        switch (this.f26132a) {
            case 0:
                return new kotlinx.serialization.internal.b0("w", b8.INSTANCE, new Annotation[0]);
            case 1:
                return new kotlinx.serialization.f("com.swiggy.android.dw.schema.properties.ViewEffect", kotlin.jvm.internal.q.a(k8.class), new kotlin.reflect.c[]{kotlin.jvm.internal.q.a(g8.class), kotlin.jvm.internal.q.a(j8.class)}, new KSerializer[]{e8.f26158a, h8.f26178a}, new Annotation[0]);
            case 2:
                return new kotlinx.serialization.internal.e(kotlinx.serialization.internal.z1.f88597a, 0);
            case 3:
                return kotlinx.serialization.json.s.a(new com.mixpanel.android.sessionreplay.models.a(9));
            case 4:
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                try {
                    Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
                    while (networkInterfaces.hasMoreElements()) {
                        Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                        while (inetAddresses.hasMoreElements()) {
                            InetAddress inetAddressNextElement = inetAddresses.nextElement();
                            if (!inetAddressNextElement.isLoopbackAddress()) {
                                String hostAddress = inetAddressNextElement.getHostAddress();
                                if (!((hostAddress != null ? StringsKt.Q(hostAddress, ':', 0, 6) : -1) < 0)) {
                                    int iQ = hostAddress != null ? StringsKt.Q(hostAddress, '%', 0, 6) : -1;
                                    if (iQ >= 0) {
                                        hostAddress = hostAddress != null ? hostAddress.substring(0, iQ) : "";
                                    }
                                    hostAddress.getClass();
                                    arrayList2.add(hostAddress);
                                } else if (hostAddress != null) {
                                    arrayList.add(hostAddress);
                                }
                            }
                        }
                        break;
                    }
                } catch (Exception unused) {
                }
                return new com.swiggy.app.core.deviceid.lib.signals.network.b(kotlin.collections.a0.j(arrayList, arrayList2));
            case 5:
                String str = Build.TAGS;
                if (!Intrinsics.e(str != null ? Boolean.valueOf(StringsKt.K(str, "test-keys", false)) : null, Boolean.TRUE) && !new File(new String[]{"/system/app/Superuser.apk", "/sbin/su", "/system/bin/su", "/system/xbin/su", "/data/local/xbin/su", "/data/local/bin/su", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/data/local/su", "/su/bin/su"}[0]).exists()) {
                    try {
                        processExec = Runtime.getRuntime().exec(new String[]{"/system/xbin/which", "su"});
                        boolean z3 = new BufferedReader(new InputStreamReader(processExec.getInputStream())).readLine() != null;
                        processExec.destroy();
                        z = z3;
                    } catch (Throwable unused2) {
                        if (processExec != null) {
                            processExec.destroy();
                        }
                        z = false;
                    }
                    if (!z) {
                        z2 = false;
                    }
                }
                return new com.swiggy.app.core.deviceid.lib.signals.system.c(z2);
            case 6:
                String str2 = Build.PRODUCT;
                String str3 = Build.HARDWARE;
                String str4 = Build.FINGERPRINT;
                String str5 = Build.MODEL;
                String str6 = Build.MANUFACTURER;
                String str7 = Build.BRAND;
                String str8 = Build.DEVICE;
                str4.getClass();
                if (!kotlin.text.x.x(str4, "generic", false) && !kotlin.text.x.x(str4, "unknown", false)) {
                    str5.getClass();
                    if (!StringsKt.K(str5, "google_sdk", false) && !StringsKt.K(str5, "Emulator", false) && !StringsKt.K(str5, "Android SDK built for x86", false)) {
                        str6.getClass();
                        if (!StringsKt.K(str6, "Genymotion", false)) {
                            str7.getClass();
                            if (kotlin.text.x.x(str7, "generic", false)) {
                                str8.getClass();
                                if (!kotlin.text.x.x(str8, "generic", false)) {
                                    if (!Intrinsics.e(str2, "google_sdk") && !Intrinsics.e(str3, "goldfish") && !Intrinsics.e(str3, "ranchu") && !Intrinsics.e(str3, "qemu")) {
                                        z2 = false;
                                    }
                                }
                            } else if (!Intrinsics.e(str2, "google_sdk")) {
                                z2 = false;
                            }
                        }
                    }
                }
                return new com.swiggy.app.core.deviceid.lib.signals.system.a(z2);
            case 7:
                Map linkedHashMap = new LinkedHashMap();
                try {
                    try {
                        processStart = new ProcessBuilder("/system/bin/getprop").redirectErrorStream(true).start();
                        try {
                            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processStart.getInputStream()));
                            while (true) {
                                try {
                                    line = bufferedReader.readLine();
                                    if (line != 0) {
                                        List listSplit$default = StringsKt__StringsKt.split$default(line, new String[]{":"}, false, 2, 2, null);
                                        if (listSplit$default != null && listSplit$default.size() == 2) {
                                            linkedHashMap.put(StringsKt.u0((String) listSplit$default.get(0)).toString(), StringsKt.u0((String) listSplit$default.get(1)).toString());
                                        }
                                    } else {
                                        try {
                                            bufferedReader.close();
                                            break;
                                        } catch (IOException unused3) {
                                        }
                                    }
                                } catch (Exception unused4) {
                                    line = bufferedReader;
                                    linkedHashMap = kotlin.collections.p0.c();
                                    if (line != 0) {
                                        try {
                                            line.close();
                                            break;
                                        } catch (IOException unused5) {
                                        }
                                    }
                                    if (processStart != null) {
                                    }
                                    return new com.swiggy.app.core.deviceid.lib.signals.system.d(linkedHashMap);
                                } catch (Throwable th2) {
                                    th = th2;
                                    r1 = bufferedReader;
                                    if (r1 != 0) {
                                        try {
                                            r1.close();
                                            break;
                                        } catch (IOException unused6) {
                                        }
                                    }
                                    if (processStart == null) {
                                        throw th;
                                    }
                                    processStart.destroy();
                                    throw th;
                                }
                                processStart.destroy();
                                return new com.swiggy.app.core.deviceid.lib.signals.system.d(linkedHashMap);
                            }
                        } catch (Exception unused7) {
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        r1 = line;
                    }
                } catch (Exception unused8) {
                    processStart = null;
                } catch (Throwable th4) {
                    th = th4;
                    processStart = null;
                }
                break;
            case 8:
                ProtoAdapter.Companion companion = ProtoAdapter.INSTANCE;
                ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
                return companion.newMapAdapter(protoAdapter, protoAdapter);
            case 9:
                ProtoAdapter.Companion companion2 = ProtoAdapter.INSTANCE;
                ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
                return companion2.newMapAdapter(protoAdapter2, protoAdapter2);
            case 10:
                ProtoAdapter.Companion companion3 = ProtoAdapter.INSTANCE;
                ProtoAdapter<String> protoAdapter3 = ProtoAdapter.STRING;
                return companion3.newMapAdapter(protoAdapter3, protoAdapter3);
            case 11:
                return ProtoAdapter.INSTANCE.newMapAdapter(ProtoAdapter.STRING, CreativeTemplateValue.ADAPTER);
            case 12:
                return ProtoAdapter.INSTANCE.newMapAdapter(ProtoAdapter.STRING, GroupedCardInfo.ADAPTER);
            case 13:
                ProtoAdapter.Companion companion4 = ProtoAdapter.INSTANCE;
                ProtoAdapter<String> protoAdapter4 = ProtoAdapter.STRING;
                return companion4.newMapAdapter(protoAdapter4, protoAdapter4);
            case 14:
                ProtoAdapter.Companion companion5 = ProtoAdapter.INSTANCE;
                ProtoAdapter<String> protoAdapter5 = ProtoAdapter.STRING;
                return companion5.newMapAdapter(protoAdapter5, protoAdapter5);
            case 15:
                ProtoAdapter.Companion companion6 = ProtoAdapter.INSTANCE;
                ProtoAdapter<String> protoAdapter6 = ProtoAdapter.STRING;
                return companion6.newMapAdapter(protoAdapter6, protoAdapter6);
            case 16:
                return ProtoAdapter.INSTANCE.newMapAdapter(ProtoAdapter.INT64, ProtoAdapter.INT32);
            case 17:
                ProtoAdapter.Companion companion7 = ProtoAdapter.INSTANCE;
                ProtoAdapter<String> protoAdapter7 = ProtoAdapter.STRING;
                return companion7.newMapAdapter(protoAdapter7, protoAdapter7);
            case 18:
                ProtoAdapter.Companion companion8 = ProtoAdapter.INSTANCE;
                ProtoAdapter<String> protoAdapter8 = ProtoAdapter.STRING;
                return companion8.newMapAdapter(protoAdapter8, protoAdapter8);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return ProtoAdapter.INSTANCE.newMapAdapter(ProtoAdapter.INT64, ProtoAdapter.INT32);
            case 20:
                ProtoAdapter.Companion companion9 = ProtoAdapter.INSTANCE;
                ProtoAdapter<String> protoAdapter9 = ProtoAdapter.STRING;
                return companion9.newMapAdapter(protoAdapter9, protoAdapter9);
            case 21:
                return ProtoAdapter.INSTANCE.newMapAdapter(ProtoAdapter.STRING, Tab.ADAPTER);
            case 22:
                return ProtoAdapter.INSTANCE.newMapAdapter(ProtoAdapter.STRING, ProtoAdapter.BOOL);
            case 23:
                return ProtoAdapter.INSTANCE.newMapAdapter(ProtoAdapter.STRING, ProtoAdapter.BOOL);
            case 24:
                return ProtoAdapter.INSTANCE.newMapAdapter(ProtoAdapter.STRING, ProtoAdapter.BOOL);
            case 25:
                return ProtoAdapter.INSTANCE.newMapAdapter(ProtoAdapter.STRING, ProtoAdapter.BOOL);
            case 26:
                return ProtoAdapter.INSTANCE.newMapAdapter(ProtoAdapter.STRING, ProtoAdapter.BOOL);
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                ProtoAdapter.Companion companion10 = ProtoAdapter.INSTANCE;
                ProtoAdapter<String> protoAdapter10 = ProtoAdapter.STRING;
                return companion10.newMapAdapter(protoAdapter10, protoAdapter10);
            case 28:
                return ProtoAdapter.INSTANCE.newMapAdapter(ProtoAdapter.STRING, SuccessResponse.PageConfigs.ADAPTER);
            default:
                ProtoAdapter.Companion companion11 = ProtoAdapter.INSTANCE;
                ProtoAdapter<String> protoAdapter11 = ProtoAdapter.STRING;
                return companion11.newMapAdapter(protoAdapter11, protoAdapter11);
        }
    }
}
