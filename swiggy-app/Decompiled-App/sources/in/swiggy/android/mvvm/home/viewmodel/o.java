package in.swiggy.android.mvvm.home.viewmodel;

import android.content.SharedPreferences;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import android.util.ArrayMap;
import android.util.Range;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.mvvm.home.l0;
import in.swiggy.android.mvvm.home.t0;
import in.swiggy.android.mvvm.home.v0;
import in.swiggy.android.overlay.data.OverlayType;
import in.swiggy.kmm.asseturlbuilder.ImageFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class o extends in.swiggy.android.tejas.oldapi.network.responses.handlers.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f57853a;
    public final /* synthetic */ w b;

    public o(w wVar) {
        this.b = wVar;
        this.f57853a = wVar;
    }

    /* JADX WARN: Code duplicated, block: B:169:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:208:0x036c A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:29:0x0072  */
    /* JADX WARN: Code duplicated, block: B:327:0x058f  */
    /* JADX WARN: Code duplicated, block: B:332:0x05a7  */
    /* JADX WARN: Code duplicated, block: B:337:0x05cd  */
    /* JADX WARN: Code duplicated, block: B:339:0x05d1  */
    /* JADX WARN: Code duplicated, block: B:346:0x05ec  */
    /* JADX WARN: Code duplicated, block: B:347:0x05fa  */
    /* JADX WARN: Code duplicated, block: B:349:0x05fe  */
    /* JADX WARN: Code duplicated, block: B:60:0x00d7  */
    @Override // in.swiggy.android.tejas.oldapi.network.responses.handlers.b
    public final void b(in.swiggy.android.tejas.commons.api.models.a aVar) throws Throwable {
        Throwable th;
        ArrayMap<String, String> arrayMap;
        in.swiggy.android.analytics.newrelic.b bVar;
        ArrayMap<String, String> arrayMap2;
        in.swiggy.android.analytics.newrelic.b bVar2;
        Pair pair;
        int iIntValue;
        int iIntValue2;
        Object next;
        Integer num;
        Integer num2;
        Integer num3;
        Integer num4;
        Range<Integer> supportedHeights;
        Integer num5;
        Range<Integer> supportedWidths;
        Integer num6;
        in.swiggy.android.tejas.oldapi.network.responses.f refundsDetail;
        in.swiggy.android.tejas.oldapi.network.responses.o oVarB;
        Boolean boolValueOf;
        String string;
        Boolean boolValueOf2;
        aVar.getClass();
        w wVar = this.b;
        Throwable th2 = null;
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(wVar), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new HomeActivityViewModel$launchResponseHandlerV2$1$handleOnSuccess$$inlined$ioScope$1(null, wVar, aVar), 2);
        int i2 = 0;
        if (aVar.getSid() != null) {
            String sid = aVar.getSid();
            if (sid != null) {
                int length = sid.length() - 1;
                int i3 = 0;
                boolean z = false;
                while (i3 <= length) {
                    boolean z2 = Intrinsics.f(sid.charAt(!z ? i3 : length), 32) <= 0;
                    if (z) {
                        if (!z2) {
                            break;
                        } else {
                            length--;
                        }
                    } else if (z2) {
                        i3++;
                    } else {
                        z = true;
                    }
                }
                String string2 = sid.subSequence(i3, length + 1).toString();
                if (string2 != null) {
                    boolValueOf2 = Boolean.valueOf(string2.length() == 0);
                } else {
                    boolValueOf2 = null;
                }
            } else {
                boolValueOf2 = null;
            }
            if (!Intrinsics.e(boolValueOf2, Boolean.TRUE)) {
                ((in.swiggy.android.repositories.saveablecontexts.f) wVar.b5()).j0(aVar.getSid());
            }
        }
        if (aVar.getTid() != null) {
            String tid = aVar.getTid();
            if (tid != null) {
                int length2 = tid.length() - 1;
                int i4 = 0;
                boolean z3 = false;
                while (i4 <= length2) {
                    boolean z4 = Intrinsics.f(tid.charAt(!z3 ? i4 : length2), 32) <= 0;
                    if (z3) {
                        if (!z4) {
                            break;
                        } else {
                            length2--;
                        }
                    } else if (z4) {
                        i4++;
                    } else {
                        z3 = true;
                    }
                }
                String string3 = tid.subSequence(i4, length2 + 1).toString();
                if (string3 != null) {
                    boolValueOf = Boolean.valueOf(string3.length() == 0);
                } else {
                    boolValueOf = null;
                }
            } else {
                boolValueOf = null;
            }
            if (!Intrinsics.e(boolValueOf, Boolean.TRUE)) {
                if (wVar.O == null) {
                    Intrinsics.l("tidRecorder");
                    throw null;
                }
                String tid2 = aVar.getTid();
                if (tid2 != null) {
                    int length3 = tid2.length() - 1;
                    int i5 = 0;
                    boolean z5 = false;
                    while (i5 <= length3) {
                        boolean z6 = Intrinsics.f(tid2.charAt(!z5 ? i5 : length3), 32) <= 0;
                        if (z5) {
                            if (!z6) {
                                break;
                            } else {
                                length3--;
                            }
                        } else if (z6) {
                            i5++;
                        } else {
                            z5 = true;
                        }
                    }
                    string = tid2.subSequence(i5, length3 + 1).toString();
                } else {
                    string = null;
                }
                in.swiggy.android.commoninterfaces.l lVar = wVar.V4;
                if (lVar == null) {
                    Intrinsics.l("webConstants");
                    throw null;
                }
                ((in.swiggy.android.feature.web.a) lVar).f50656c.getClass();
                in.swiggy.android.network.interceptors.v.y(string, "https://disc.swiggy.comapi/v2/launch", wVar.b5());
            }
        }
        if (aVar.getData() != null) {
            in.swiggy.android.tejas.oldapi.network.responses.r rVar = (in.swiggy.android.tejas.oldapi.network.responses.r) aVar.getData();
            in.swiggy.android.tejas.oldapi.network.responses.q qVarC = rVar != null ? rVar.c() : null;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            in.swiggy.android.tejas.oldapi.network.responses.r rVar2 = (in.swiggy.android.tejas.oldapi.network.responses.r) aVar.getData();
            if (rVar2 != null && (oVarB = rVar2.b()) != null) {
                List generic = oVarB.getGeneric();
                if (generic != null) {
                    Iterator it = generic.iterator();
                    while (it.hasNext()) {
                        Map info = ((in.swiggy.android.tejas.oldapi.network.responses.d) it.next()).getInfo();
                        if (info != null) {
                            linkedHashMap.putAll(info);
                        }
                    }
                }
                in.swiggy.android.tejas.oldapi.network.responses.i edgeCacheApiConfiguration = oVarB.getEdgeCacheApiConfiguration();
                if (edgeCacheApiConfiguration != null) {
                    Boolean enableMenuEdgeCache = edgeCacheApiConfiguration.getEnableMenuEdgeCache();
                    if (enableMenuEdgeCache != null) {
                        linkedHashMap.put("enable_menu_edge_cache", String.valueOf(enableMenuEdgeCache.booleanValue()));
                    }
                    Map edgeCacheApiHeaders = edgeCacheApiConfiguration.getEdgeCacheApiHeaders();
                    if (edgeCacheApiHeaders != null) {
                        for (Map.Entry entry : edgeCacheApiHeaders.entrySet()) {
                            linkedHashMap.put(((in.swiggy.android.tejas.oldapi.network.responses.j) entry.getValue()).getApiPath(), in.swiggy.android.tejas.commons.utils.a.a().c(((in.swiggy.android.tejas.oldapi.network.responses.j) entry.getValue()).getHeaders()));
                        }
                    }
                }
            }
            if (qVarC != null) {
                w wVar2 = this.f57853a;
                kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(wVar2), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new HomeActivityViewModel$LaunchResponseHandlerV1$handleOnSuccess$$inlined$ioScope$1(null, wVar2, aVar, qVarC, linkedHashMap), 2);
                AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) wVar2.m4().get())).a();
                if (com.bumptech.glide.d.g0(appTypeA) || com.bumptech.glide.d.c0(appTypeA)) {
                    wVar2.R4().a(l0.f57591a);
                }
                if (!wVar2.g5().e() && qVarC.croutonData != null) {
                    in.swiggy.android.mvvm.viewmodels.a0 a0VarI5 = wVar2.i5();
                    a0VarI5.a().t(qVarC.croutonData);
                    in.swiggy.android.tejas.oldapi.network.responses.p pVar = (in.swiggy.android.tejas.oldapi.network.responses.p) a0VarI5.p.b;
                    if (com.google.android.play.core.appupdate.b.z0((pVar == null || (refundsDetail = pVar.getRefundsDetail()) == null) ? null : refundsDetail.getRefundId())) {
                        a0VarI5.d().t(Boolean.TRUE);
                    }
                    if (a0VarI5.g()) {
                        a0VarI5.c().t(Boolean.TRUE);
                    }
                }
                wVar2.Z4().edit().putBoolean("fire_launch_api_after_order_placed", false).apply();
                in.swiggy.android.repositories.interfaces.b bVar3 = wVar2.N4;
                if (bVar3 == null) {
                    Intrinsics.l("xpExperimentContext");
                    throw null;
                }
                ((in.swiggy.android.repositories.saveablecontexts.h) bVar3).e(qVarC.xpConfigMap);
                String strB = in.swiggy.android.apputils.r.b(wVar2.Z4());
                in.swiggy.android.commons.utils.imageutil.g gVar = in.swiggy.android.commons.utils.imageutil.g.f31990a;
                if (com.google.android.play.core.appupdate.b.v0(strB)) {
                    in.swiggy.android.commons.utils.imageutil.g.f31997i = strB;
                }
                IFeatureFlags iFeatureFlagsL4 = wVar2.L4();
                in.swiggy.android.repositories.interfaces.b bVar4 = wVar2.N4;
                if (bVar4 == null) {
                    Intrinsics.l("xpExperimentContext");
                    throw null;
                }
                SharedPreferences sharedPreferencesZ4 = wVar2.Z4();
                boolean zC0 = com.bumptech.glide.d.c0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) wVar2.m4().get())).a());
                String value = iFeatureFlagsL4.getValue("common_native_image_format");
                if (value == null) {
                    value = "f_avif";
                }
                if (!value.equals("f_webp")) {
                    boolean z7 = zC0 && com.facebook.appevents.j.O(iFeatureFlagsL4.getValue("enable_webp_fallback_for_old_devices"), com.facebook.appevents.j.O("true", true));
                    if (!zC0 || !value.equals("f_auto")) {
                        String strB2 = ((in.swiggy.android.repositories.saveablecontexts.h) bVar4).b("ux4_image_format", "f_avif");
                        String string4 = sharedPreferencesZ4.getString("native_image_format", "f_avif");
                        if (string4 == null) {
                            string4 = "f_avif";
                        }
                        value = (string4.equals("f_avif") || string4.equals("f_auto")) ? strB2 : string4;
                        if (z7 && value.equals("f_avif") && Build.VERSION.SDK_INT < 31) {
                            value = "f_webp";
                        }
                    } else if (!z7 || Build.VERSION.SDK_INT >= 31) {
                        value = "f_avif";
                    } else {
                        value = "f_webp";
                    }
                }
                in.swiggy.android.commons.utils.imageutil.g gVar2 = in.swiggy.android.commons.utils.imageutil.g.f31990a;
                in.swiggy.android.commons.utils.imageutil.g.f31991c = com.google.android.play.core.appupdate.b.v0(value) ? value : "f_avif";
                wVar2.D4();
                int iHashCode = value.hashCode();
                if (iHashCode != -1284053528) {
                    if (iHashCode != -1284052917) {
                        if (iHashCode == -1283414059 && !value.equals("f_webp")) {
                            ImageFormat imageFormat = ImageFormat.Avif;
                        } else {
                            ImageFormat imageFormat2 = ImageFormat.Avif;
                        }
                    } else if (value.equals("f_avif")) {
                        ImageFormat imageFormat3 = ImageFormat.Avif;
                    } else {
                        ImageFormat imageFormat4 = ImageFormat.Avif;
                    }
                } else if (value.equals("f_auto")) {
                    ImageFormat imageFormat5 = ImageFormat.Avif;
                } else {
                    ImageFormat imageFormat6 = ImageFormat.Avif;
                }
                in.swiggy.android.apputils.vp9.c cVarA = in.swiggy.android.apputils.vp9.d.a(wVar2.L4());
                in.swiggy.android.repositories.interfaces.b bVar5 = wVar2.N4;
                if (bVar5 == null) {
                    Intrinsics.l("xpExperimentContext");
                    throw null;
                }
                SharedPreferences sharedPreferencesZ5 = wVar2.Z4();
                int i6 = cVarA.f30421a;
                int i7 = cVarA.b;
                boolean z8 = cVarA.f30422c;
                HomeActivityViewModel$LaunchResponseHandlerV1$handleOnSuccess$3 homeActivityViewModel$LaunchResponseHandlerV1$handleOnSuccess$3 = new HomeActivityViewModel$LaunchResponseHandlerV1$handleOnSuccess$3(this);
                String strB3 = ((in.swiggy.android.repositories.saveablecontexts.h) bVar5).b("ux4_video_format_new", "f_webm");
                String str = "";
                String str2 = !Intrinsics.e(StringsKt.u0(strB3).toString(), "null") ? strB3 : "";
                String string5 = sharedPreferencesZ5.getString("native_video_format", "f_webm");
                if (string5 == null || Intrinsics.e(StringsKt.u0(string5).toString(), "null")) {
                    string5 = "";
                }
                if (!string5.equals("f_webm")) {
                    th = null;
                    str2 = string5;
                } else if (!str2.equals("f_webm") || z8) {
                    th = null;
                } else {
                    try {
                        MediaCodecInfo[] codecInfos = new MediaCodecList(0).getCodecInfos();
                        codecInfos.getClass();
                        ArrayList arrayList = new ArrayList();
                        for (MediaCodecInfo mediaCodecInfo : codecInfos) {
                            if (!mediaCodecInfo.isEncoder()) {
                                arrayList.add(mediaCodecInfo);
                            }
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            Object next2 = it2.next();
                            String[] supportedTypes = ((MediaCodecInfo) next2).getSupportedTypes();
                            supportedTypes.getClass();
                            int length4 = supportedTypes.length;
                            int i8 = 0;
                            while (i8 < length4) {
                                th = th2;
                                try {
                                    String str3 = supportedTypes[i8];
                                    str3.getClass();
                                    Iterator it3 = it2;
                                    if (StringsKt.K(str3, "vp9", false)) {
                                        arrayList2.add(next2);
                                        it2 = it3;
                                        th2 = th;
                                        break;
                                    } else {
                                        i8++;
                                        it2 = it3;
                                        th2 = th;
                                    }
                                } catch (RuntimeException e2) {
                                    e = e2;
                                    in.swiggy.android.commons.utils.w.i("MediaPlatformUtil", e.getMessage(), e);
                                    pair = new Pair(0, 0);
                                    iIntValue = ((Number) pair.f87263a).intValue();
                                    iIntValue2 = ((Number) pair.b).intValue();
                                    if (((Boolean) in.swiggy.android.apputils.r.f30386f.getF87262a()).booleanValue()) {
                                        homeActivityViewModel$LaunchResponseHandlerV1$handleOnSuccess$3.invoke(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
                                    } else {
                                        homeActivityViewModel$LaunchResponseHandlerV1$handleOnSuccess$3.invoke(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
                                    }
                                    str2 = str;
                                    in.swiggy.android.commons.utils.imageutil.g.f31992d = str2;
                                    if (wVar2.s.b) {
                                        wVar2.e4();
                                    }
                                    wVar2.R4().a(v0.f57691a);
                                    wVar2.R4().a(t0.f57687a);
                                    arrayMap = qVarC.mSettingsList;
                                    if (arrayMap != null) {
                                        bVar = wVar2.l2;
                                        if (bVar == null) {
                                            Intrinsics.l("newRelicPerformanceUtils");
                                            throw th;
                                        }
                                        HashMap map = new HashMap();
                                        map.put("error_type", "launch_api_empty_settings");
                                        bVar.a("app_launch_apis_call_event", map);
                                    } else {
                                        bVar = wVar2.l2;
                                        if (bVar == null) {
                                            Intrinsics.l("newRelicPerformanceUtils");
                                            throw th;
                                        }
                                        HashMap map2 = new HashMap();
                                        map2.put("error_type", "launch_api_empty_settings");
                                        bVar.a("app_launch_apis_call_event", map2);
                                    }
                                    arrayMap2 = qVarC.xpConfigMap;
                                    if (arrayMap2 != null) {
                                    }
                                    bVar2 = wVar2.l2;
                                    if (bVar2 != null) {
                                        Intrinsics.l("newRelicPerformanceUtils");
                                        throw th;
                                    }
                                    HashMap map3 = new HashMap();
                                    map3.put("error_type", "launch_api_empty_xp");
                                    bVar2.a("app_launch_apis_call_event", map3);
                                }
                            }
                        }
                        th = th2;
                        if (arrayList2.isEmpty()) {
                            pair = new Pair(0, 0);
                        } else {
                            ArrayList arrayList3 = new ArrayList();
                            Iterator it4 = arrayList2.iterator();
                            while (it4.hasNext()) {
                                MediaCodecInfo.CodecCapabilities capabilitiesForType = ((MediaCodecInfo) it4.next()).getCapabilitiesForType("video/x-vnd.on2.vp9");
                                Object videoCapabilities = capabilitiesForType != null ? capabilitiesForType.getVideoCapabilities() : th;
                                if (videoCapabilities != null) {
                                    arrayList3.add(videoCapabilities);
                                }
                            }
                            if (arrayList3.isEmpty()) {
                                pair = new Pair(0, 0);
                            } else {
                                Iterator it5 = arrayList3.iterator();
                                if (it5.hasNext()) {
                                    next = it5.next();
                                    if (it5.hasNext()) {
                                        MediaCodecInfo.VideoCapabilities videoCapabilities2 = (MediaCodecInfo.VideoCapabilities) next;
                                        Range<Integer> supportedWidths2 = videoCapabilities2.getSupportedWidths();
                                        long jIntValue = (supportedWidths2 == null || (num4 = (Integer) supportedWidths2.getUpper()) == null) ? 0 : num4.intValue();
                                        Range<Integer> supportedHeights2 = videoCapabilities2.getSupportedHeights();
                                        long jIntValue2 = jIntValue * ((long) ((supportedHeights2 == null || (num3 = (Integer) supportedHeights2.getUpper()) == null) ? 0 : num3.intValue()));
                                        while (true) {
                                            Object next3 = it5.next();
                                            MediaCodecInfo.VideoCapabilities videoCapabilities3 = (MediaCodecInfo.VideoCapabilities) next3;
                                            Range<Integer> supportedWidths3 = videoCapabilities3.getSupportedWidths();
                                            long jIntValue3 = (supportedWidths3 == null || (num2 = (Integer) supportedWidths3.getUpper()) == null) ? i2 : num2.intValue();
                                            Range<Integer> supportedHeights3 = videoCapabilities3.getSupportedHeights();
                                            long jIntValue4 = jIntValue3 * ((long) ((supportedHeights3 == null || (num = (Integer) supportedHeights3.getUpper()) == null) ? 0 : num.intValue()));
                                            if (jIntValue2 < jIntValue4) {
                                                next = next3;
                                                jIntValue2 = jIntValue4;
                                            }
                                            if (!it5.hasNext()) {
                                                break;
                                            } else {
                                                i2 = 0;
                                            }
                                        }
                                    }
                                } else {
                                    next = th;
                                }
                                MediaCodecInfo.VideoCapabilities videoCapabilities4 = (MediaCodecInfo.VideoCapabilities) next;
                                pair = new Pair(Integer.valueOf((videoCapabilities4 == null || (supportedWidths = videoCapabilities4.getSupportedWidths()) == null || (num6 = (Integer) supportedWidths.getUpper()) == null) ? 0 : num6.intValue()), Integer.valueOf((videoCapabilities4 == null || (supportedHeights = videoCapabilities4.getSupportedHeights()) == null || (num5 = (Integer) supportedHeights.getUpper()) == null) ? 0 : num5.intValue()));
                            }
                        }
                    } catch (RuntimeException e3) {
                        e = e3;
                        th = th2;
                    }
                    iIntValue = ((Number) pair.f87263a).intValue();
                    iIntValue2 = ((Number) pair.b).intValue();
                    if (((Boolean) in.swiggy.android.apputils.r.f30386f.getF87262a()).booleanValue() || iIntValue < i6 || iIntValue2 < i7) {
                        homeActivityViewModel$LaunchResponseHandlerV1$handleOnSuccess$3.invoke(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
                    } else {
                        str = str2;
                    }
                    str2 = str;
                }
                in.swiggy.android.commons.utils.imageutil.g.f31992d = str2;
                if (wVar2.s.b) {
                    wVar2.e4();
                }
                wVar2.R4().a(v0.f57691a);
                wVar2.R4().a(t0.f57687a);
                arrayMap = qVarC.mSettingsList;
                if (arrayMap != null || arrayMap.isEmpty()) {
                    bVar = wVar2.l2;
                    if (bVar == null) {
                        Intrinsics.l("newRelicPerformanceUtils");
                        throw th;
                    }
                    HashMap map4 = new HashMap();
                    map4.put("error_type", "launch_api_empty_settings");
                    bVar.a("app_launch_apis_call_event", map4);
                }
                arrayMap2 = qVarC.xpConfigMap;
                if (arrayMap2 != null || arrayMap2.isEmpty()) {
                    bVar2 = wVar2.l2;
                    if (bVar2 != null) {
                        Intrinsics.l("newRelicPerformanceUtils");
                        throw th;
                    }
                    HashMap map5 = new HashMap();
                    map5.put("error_type", "launch_api_empty_xp");
                    bVar2.a("app_launch_apis_call_event", map5);
                }
            }
        }
    }

    @Override // in.swiggy.android.tejas.oldapi.network.responses.handlers.b
    public final boolean d() {
        return w.W3(this.b);
    }

    @Override // in.swiggy.android.tejas.oldapi.network.responses.handlers.b
    public final void e(in.swiggy.android.tejas.oldapi.network.responses.p pVar) {
        String croutonId;
        pVar.getClass();
        w wVar = this.f57853a;
        if (!wVar.g5().e()) {
            in.swiggy.android.mvvm.viewmodels.a0 a0VarI5 = wVar.i5();
            a0VarI5.a().t(pVar);
            a0VarI5.c().t(Boolean.TRUE);
            a0VarI5.e(a0VarI5.j());
            return;
        }
        in.swiggy.android.overlay.handler.b bVarG5 = wVar.g5();
        in.swiggy.android.overlay.handler.b bVarG6 = wVar.g5();
        OverlayType overlayType = OverlayType.PAYMENT_OVERLAY;
        int iC = bVarG6.c(overlayType);
        wVar.g5();
        wVar.g5();
        int i2 = 1;
        List listJ = kotlin.collections.a0.j(0, 1);
        in.swiggy.android.tejas.oldapi.network.responses.f fVarC = pVar.c();
        if (fVarC == null || (croutonId = fVarC.getCroutonId()) == null) {
            croutonId = "";
        }
        bVarG5.a(new in.swiggy.android.overlay.data.c(new in.swiggy.android.overlay.data.b(iC, listJ, overlayType, (Function0) new in.swiggy.android.discovery.pageviewmodels.p(wVar, pVar, i2), (Function0) new in.swiggy.android.discovery.pageviewmodels.q(wVar, 3), true, croutonId, 128)), false);
    }

    @Override // in.swiggy.android.tejas.oldapi.network.responses.handlers.b
    public final void f(in.swiggy.android.tejas.oldapi.network.responses.p pVar) {
        String refundId;
        pVar.getClass();
        w wVar = this.f57853a;
        if (!wVar.g5().e()) {
            in.swiggy.android.mvvm.viewmodels.a0 a0VarI5 = wVar.i5();
            a0VarI5.a().t(pVar);
            a0VarI5.d().t(Boolean.TRUE);
            a0VarI5.f(a0VarI5.k());
            return;
        }
        in.swiggy.android.overlay.handler.b bVarG5 = wVar.g5();
        in.swiggy.android.overlay.handler.b bVarG6 = wVar.g5();
        OverlayType overlayType = OverlayType.REFUND_OVERLAY;
        int iC = bVarG6.c(overlayType);
        wVar.g5();
        int i2 = 0;
        wVar.g5();
        List listJ = kotlin.collections.a0.j(0, 1);
        in.swiggy.android.tejas.oldapi.network.responses.f refundsDetail = pVar.getRefundsDetail();
        if (refundsDetail == null || (refundId = refundsDetail.getRefundId()) == null) {
            refundId = "";
        }
        bVarG5.a(new in.swiggy.android.overlay.data.c(new in.swiggy.android.overlay.data.b(iC, listJ, overlayType, (Function0) new in.swiggy.android.discovery.pageviewmodels.p(wVar, pVar, i2), (Function0) new in.swiggy.android.discovery.pageviewmodels.q(wVar, i2), true, refundId, 128)), false);
    }

    @Override // in.swiggy.android.tejas.oldapi.network.responses.handlers.b
    public final void g(in.swiggy.android.tejas.commons.api.models.a aVar) {
        dagger.a aVar2 = this.f57853a.N;
        if (aVar2 == null) {
            Intrinsics.l("mHudDebugTracking");
            throw null;
        }
        in.swiggy.android.utils.croutons.a aVar3 = (in.swiggy.android.utils.croutons.a) aVar2.get();
        aVar3.getClass();
        Pair pair = new Pair("status_code", aVar.getStatusCode());
        in.swiggy.android.tejas.oldapi.network.responses.q qVar = (in.swiggy.android.tejas.oldapi.network.responses.q) aVar.getData();
        Map mapG = p0.g(pair, new Pair("has_feedback", qVar != null ? Boolean.valueOf(qVar.a()) : null));
        in.swiggy.android.analytics.interfaces.a aVar4 = aVar3.f68009a;
        aVar4.a(aVar4.t("HUD-related_screen", "launch-api-response", mapG.toString(), 9999));
    }

    @Override // in.swiggy.android.tejas.oldapi.network.responses.handlers.b
    public final void h(in.swiggy.android.tejas.commons.api.models.a aVar) {
    }

    @Override // in.swiggy.android.tejas.oldapi.network.responses.handlers.b
    public final void i(in.swiggy.android.tejas.commons.api.models.a aVar) {
    }
}
