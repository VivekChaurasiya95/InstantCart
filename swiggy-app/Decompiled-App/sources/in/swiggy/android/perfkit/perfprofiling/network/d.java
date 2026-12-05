package in.swiggy.android.perfkit.perfprofiling.network;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.TrafficStats;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.SystemClock;
import android.telephony.CellInfo;
import android.telephony.CellInfoCdma;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoNr;
import android.telephony.CellInfoWcdma;
import android.telephony.TelephonyManager;
import androidx.camera.camera2.internal.l;
import androidx.work.impl.model.p;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import defpackage.w;
import in.swiggy.android.deeplinks.processor.EditReceiverDetailsProcessor;
import in.swiggy.android.perfkit.perfprofiling.constants.PerformanceLevel;
import in.swiggy.android.widget.compact.item.v2.compose.factory.j;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends in.swiggy.android.perfkit.perfprofiling.base.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Context f61984f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile NetworkProfile f61985g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final q0 f61986h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f61987i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Lazy f61988j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f61989k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f61990l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context, j jVar) {
        super(jVar);
        context.getClass();
        this.f61984f = context;
        NetworkProfile networkProfile = NetworkProfile.UNKNOWN;
        this.f61985g = networkProfile;
        this.f61986h = i.a(networkProfile);
        final int i2 = 0;
        this.f61987i = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.perfkit.perfprofiling.network.b
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                d dVar = this.b;
                switch (i3) {
                    case 0:
                        return new in.swiggy.android.perfkit.perfprofiling.network.utils.b(dVar.b());
                    case 1:
                        Object systemService = dVar.f61984f.getSystemService("connectivity");
                        if (systemService instanceof ConnectivityManager) {
                            return (ConnectivityManager) systemService;
                        }
                        return null;
                    case 2:
                        Object systemService2 = dVar.f61984f.getApplicationContext().getSystemService("wifi");
                        if (systemService2 instanceof WifiManager) {
                            return (WifiManager) systemService2;
                        }
                        return null;
                    default:
                        Object systemService3 = dVar.f61984f.getSystemService(EditReceiverDetailsProcessor.KEY_RECEIVER_NUMBER);
                        if (systemService3 instanceof TelephonyManager) {
                            return (TelephonyManager) systemService3;
                        }
                        return null;
                }
            }
        });
        final int i3 = 1;
        this.f61988j = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.perfkit.perfprofiling.network.b
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                d dVar = this.b;
                switch (i4) {
                    case 0:
                        return new in.swiggy.android.perfkit.perfprofiling.network.utils.b(dVar.b());
                    case 1:
                        Object systemService = dVar.f61984f.getSystemService("connectivity");
                        if (systemService instanceof ConnectivityManager) {
                            return (ConnectivityManager) systemService;
                        }
                        return null;
                    case 2:
                        Object systemService2 = dVar.f61984f.getApplicationContext().getSystemService("wifi");
                        if (systemService2 instanceof WifiManager) {
                            return (WifiManager) systemService2;
                        }
                        return null;
                    default:
                        Object systemService3 = dVar.f61984f.getSystemService(EditReceiverDetailsProcessor.KEY_RECEIVER_NUMBER);
                        if (systemService3 instanceof TelephonyManager) {
                            return (TelephonyManager) systemService3;
                        }
                        return null;
                }
            }
        });
        final int i4 = 2;
        this.f61989k = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.perfkit.perfprofiling.network.b
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                d dVar = this.b;
                switch (i5) {
                    case 0:
                        return new in.swiggy.android.perfkit.perfprofiling.network.utils.b(dVar.b());
                    case 1:
                        Object systemService = dVar.f61984f.getSystemService("connectivity");
                        if (systemService instanceof ConnectivityManager) {
                            return (ConnectivityManager) systemService;
                        }
                        return null;
                    case 2:
                        Object systemService2 = dVar.f61984f.getApplicationContext().getSystemService("wifi");
                        if (systemService2 instanceof WifiManager) {
                            return (WifiManager) systemService2;
                        }
                        return null;
                    default:
                        Object systemService3 = dVar.f61984f.getSystemService(EditReceiverDetailsProcessor.KEY_RECEIVER_NUMBER);
                        if (systemService3 instanceof TelephonyManager) {
                            return (TelephonyManager) systemService3;
                        }
                        return null;
                }
            }
        });
        final int i5 = 3;
        this.f61990l = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.perfkit.perfprofiling.network.b
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                d dVar = this.b;
                switch (i6) {
                    case 0:
                        return new in.swiggy.android.perfkit.perfprofiling.network.utils.b(dVar.b());
                    case 1:
                        Object systemService = dVar.f61984f.getSystemService("connectivity");
                        if (systemService instanceof ConnectivityManager) {
                            return (ConnectivityManager) systemService;
                        }
                        return null;
                    case 2:
                        Object systemService2 = dVar.f61984f.getApplicationContext().getSystemService("wifi");
                        if (systemService2 instanceof WifiManager) {
                            return (WifiManager) systemService2;
                        }
                        return null;
                    default:
                        Object systemService3 = dVar.f61984f.getSystemService(EditReceiverDetailsProcessor.KEY_RECEIVER_NUMBER);
                        if (systemService3 instanceof TelephonyManager) {
                            return (TelephonyManager) systemService3;
                        }
                        return null;
                }
            }
        });
    }

    @Override // in.swiggy.android.perfkit.perfprofiling.base.a
    public final float a() {
        return 5.0f;
    }

    @Override // in.swiggy.android.perfkit.perfprofiling.base.a
    public final int c() {
        return 4;
    }

    @Override // in.swiggy.android.perfkit.perfprofiling.base.a
    public final in.swiggy.android.perfkit.perfprofiling.base.b d() {
        NetworkAvailability networkAvailability;
        int i2;
        NetworkPerformanceManager$NetworkType networkPerformanceManager$NetworkType;
        int iCalculateSignalLevel;
        int level;
        NetworkPerformanceManager$NetworkGeneration networkPerformanceManager$NetworkGeneration;
        int i3;
        PerformanceLevel performanceLevel;
        PerformanceLevel performanceLevel2;
        PerformanceLevel performanceLevel3;
        PerformanceLevel performanceLevel4;
        Network activeNetwork;
        ConnectivityManager connectivityManager;
        ConnectivityManager connectivityManager2 = (ConnectivityManager) this.f61988j.getF87262a();
        NetworkCapabilities networkCapabilities = (connectivityManager2 == null || (activeNetwork = connectivityManager2.getActiveNetwork()) == null || (connectivityManager = (ConnectivityManager) this.f61988j.getF87262a()) == null) ? null : connectivityManager.getNetworkCapabilities(activeNetwork);
        boolean z = networkCapabilities != null && (networkCapabilities.hasTransport(1) || networkCapabilities.hasTransport(0));
        boolean zHasCapability = networkCapabilities != null ? networkCapabilities.hasCapability(12) : false;
        boolean zHasCapability2 = networkCapabilities != null ? networkCapabilities.hasCapability(16) : false;
        boolean zHasCapability3 = networkCapabilities != null ? networkCapabilities.hasCapability(17) : false;
        if (!z || !zHasCapability) {
            networkAvailability = NetworkAvailability.NO_NETWORK;
        } else if (zHasCapability3) {
            networkAvailability = NetworkAvailability.CAPTIVE_PORTAL;
        } else {
            networkAvailability = zHasCapability2 ? NetworkAvailability.VALIDATED : NetworkAvailability.VALIDATING;
        }
        in.swiggy.android.perfkit.perfprofiling.network.utils.b bVar = (in.swiggy.android.perfkit.perfprofiling.network.utils.b) this.f61987i.getF87262a();
        in.swiggy.android.perfkit.perfprofiling.network.utils.a aVar = bVar.f61995d;
        long totalRxBytes = TrafficStats.getTotalRxBytes();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j2 = totalRxBytes - bVar.f61994c;
        boolean z2 = z;
        long j3 = jElapsedRealtime - bVar.b;
        double dExp = ((j2 * 1.0d) / j3) * 8.0d;
        bVar.b = jElapsedRealtime;
        bVar.f61994c = totalRxBytes;
        if (j3 != 0 && dExp >= 10.0d) {
            int i4 = aVar.f61992c;
            if (i4 > aVar.b) {
                dExp = Math.exp((Math.log(dExp) * 0.05d) + (Math.log(aVar.f61991a) * 0.95d));
            } else if (i4 > 0) {
                double d2 = i4;
                double d3 = (0.95d * d2) / (d2 + 1.0d);
                dExp = Math.exp((Math.log(dExp) * (1.0d - d3)) + (Math.log(aVar.f61991a) * d3));
            }
            aVar.f61991a = dExp;
            aVar.f61992c++;
        }
        double d4 = aVar.f61991a;
        bVar.f61993a.c("BANDWIDTH AVERAGE: " + d4 + " Kb/s");
        int linkDownstreamBandwidthKbps = networkCapabilities != null ? networkCapabilities.getLinkDownstreamBandwidthKbps() : 0;
        b().c(l.j(linkDownstreamBandwidthKbps, "DOWNLOAD SPEED: ", " Kb/s"));
        if (networkCapabilities == null) {
            networkPerformanceManager$NetworkType = NetworkPerformanceManager$NetworkType.UNKNOWN;
            i2 = 0;
        } else {
            if (networkCapabilities.hasTransport(1)) {
                networkPerformanceManager$NetworkType = NetworkPerformanceManager$NetworkType.WIFI;
                i2 = 0;
            } else {
                i2 = 0;
                networkPerformanceManager$NetworkType = networkCapabilities.hasTransport(0) ? NetworkPerformanceManager$NetworkType.CELLULAR : NetworkPerformanceManager$NetworkType.UNKNOWN;
            }
            b().c(w.k("NETWORK TYPE: ", networkPerformanceManager$NetworkType.name()));
        }
        WifiManager wifiManager = (WifiManager) this.f61989k.getF87262a();
        if (wifiManager == null) {
            iCalculateSignalLevel = i2;
        } else {
            iCalculateSignalLevel = Build.VERSION.SDK_INT >= 30 ? wifiManager.calculateSignalLevel(wifiManager.getConnectionInfo().getRssi()) : WifiManager.calculateSignalLevel(wifiManager.getConnectionInfo().getRssi(), 5);
            b().c(l.i(iCalculateSignalLevel, "WIFI SIGNAL LEVEL: "));
        }
        TelephonyManager telephonyManager = (TelephonyManager) this.f61990l.getF87262a();
        if (telephonyManager == null) {
            i3 = i2;
        } else {
            try {
                List<CellInfo> allCellInfo = telephonyManager.getAllCellInfo();
                CellInfo cellInfo = allCellInfo != null ? (CellInfo) CollectionsKt.firstOrNull(allCellInfo) : null;
                if (cellInfo instanceof CellInfoLte) {
                    level = ((CellInfoLte) cellInfo).getCellSignalStrength().getLevel();
                } else if (cellInfo instanceof CellInfoGsm) {
                    level = ((CellInfoGsm) cellInfo).getCellSignalStrength().getLevel();
                } else if (cellInfo instanceof CellInfoCdma) {
                    level = ((CellInfoCdma) cellInfo).getCellSignalStrength().getLevel();
                } else if (cellInfo instanceof CellInfoWcdma) {
                    level = ((CellInfoWcdma) cellInfo).getCellSignalStrength().getLevel();
                } else {
                    level = (Build.VERSION.SDK_INT < 29 || !(cellInfo instanceof CellInfoNr)) ? 0 : ((CellInfoNr) cellInfo).getCellSignalStrength().getLevel();
                }
            } catch (SecurityException unused) {
            }
            b().c(l.i(level, "CELLULAR SIGNAL LEVEL: "));
            try {
                int dataNetworkType = telephonyManager.getDataNetworkType();
                if (dataNetworkType != 20) {
                    switch (dataNetworkType) {
                        case 1:
                        case 2:
                        case 4:
                        case 7:
                        case 11:
                            networkPerformanceManager$NetworkGeneration = NetworkPerformanceManager$NetworkGeneration.NETWORK_2G;
                            break;
                        case 3:
                        case 5:
                        case 6:
                        case 8:
                        case 9:
                        case 10:
                        case 12:
                        case 14:
                        case 15:
                            networkPerformanceManager$NetworkGeneration = NetworkPerformanceManager$NetworkGeneration.NETWORK_3G;
                            break;
                        case 13:
                            networkPerformanceManager$NetworkGeneration = NetworkPerformanceManager$NetworkGeneration.NETWORK_4G;
                            break;
                        default:
                            networkPerformanceManager$NetworkGeneration = NetworkPerformanceManager$NetworkGeneration.UNKNOWN;
                            break;
                    }
                } else {
                    networkPerformanceManager$NetworkGeneration = NetworkPerformanceManager$NetworkGeneration.NETWORK_5G;
                }
            } catch (SecurityException unused2) {
                networkPerformanceManager$NetworkGeneration = NetworkPerformanceManager$NetworkGeneration.UNKNOWN;
            }
            b().c(w.k("CELLULAR NETWORK GENERATION: ", networkPerformanceManager$NetworkGeneration.name()));
            int i5 = c.f61983a[networkPerformanceManager$NetworkGeneration.ordinal()];
            if (i5 == 1) {
                i3 = 0;
            } else if (i5 == 2) {
                i3 = (level + 1) / 2;
            } else if (i5 == 3) {
                i3 = (level + 2) / 2;
            } else if (i5 == 4) {
                i3 = (level + 3) / 2;
            } else {
                if (i5 != 5) {
                    p.j();
                    return null;
                }
                i3 = (level + 4) / 2;
            }
            b().c(l.i(i3, "CELLULAR SIGNAL STRENGTH: "));
        }
        networkAvailability.getClass();
        networkPerformanceManager$NetworkType.getClass();
        if (z2) {
            Float fValueOf = Float.valueOf(1.0f);
            if (linkDownstreamBandwidthKbps >= 10000) {
                performanceLevel = PerformanceLevel.EXCELLENT;
            } else if (linkDownstreamBandwidthKbps >= 5000) {
                performanceLevel = PerformanceLevel.HIGH;
            } else {
                performanceLevel = linkDownstreamBandwidthKbps >= 2000 ? PerformanceLevel.AVERAGE : PerformanceLevel.LOW;
            }
            b().c(w.k("DOWNLOAD SPEED TYPE: ", performanceLevel.name()));
            if (d4 <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                performanceLevel2 = null;
            } else if (d4 < 150.0d) {
                performanceLevel2 = PerformanceLevel.LOW;
            } else if (d4 < 550.0d) {
                performanceLevel2 = PerformanceLevel.AVERAGE;
            } else {
                performanceLevel2 = d4 < 2000.0d ? PerformanceLevel.HIGH : PerformanceLevel.EXCELLENT;
            }
            if (performanceLevel2 != null) {
                b().c(w.k("BANDWIDTH AVERAGE STRENGTH TYPE: ", performanceLevel2.name()));
            }
            PerformanceLevel performanceLevel5 = (performanceLevel2 != null && (performanceLevel.getLevel() < PerformanceLevel.HIGH.getLevel() || performanceLevel2.getLevel() > PerformanceLevel.AVERAGE.getLevel())) ? performanceLevel2 : null;
            int i6 = c.b[networkPerformanceManager$NetworkType.ordinal()];
            if (i6 != 1) {
                if (i6 != 2) {
                    performanceLevel3 = null;
                } else if (i3 >= 4) {
                    performanceLevel3 = PerformanceLevel.EXCELLENT;
                } else if (i3 >= 3) {
                    performanceLevel3 = PerformanceLevel.HIGH;
                } else {
                    performanceLevel3 = i3 >= 2 ? PerformanceLevel.AVERAGE : PerformanceLevel.LOW;
                }
            } else if (iCalculateSignalLevel >= 4) {
                performanceLevel3 = PerformanceLevel.EXCELLENT;
            } else if (iCalculateSignalLevel >= 3) {
                performanceLevel3 = PerformanceLevel.HIGH;
            } else {
                performanceLevel3 = iCalculateSignalLevel >= 2 ? PerformanceLevel.AVERAGE : PerformanceLevel.LOW;
            }
            if (performanceLevel3 != null) {
                b().c(w.k("SIGNAL STRENGTH TYPE: ", performanceLevel3.name()));
            }
            ArrayList<Pair> arrayList = new ArrayList();
            arrayList.add(new Pair(performanceLevel, Float.valueOf(2.0f)));
            if (performanceLevel3 != null) {
                arrayList.add(new Pair(performanceLevel3, fValueOf));
            }
            if (performanceLevel5 != null) {
                arrayList.add(new Pair(performanceLevel5, fValueOf));
            }
            PerformanceLevel performanceLevelW = in.swiggy.android.foodcartcommons.services.c.w(arrayList);
            float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            float level2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            for (Pair pair : arrayList) {
                PerformanceLevel performanceLevel6 = performanceLevelW;
                PerformanceLevel performanceLevel7 = (PerformanceLevel) pair.f87263a;
                float fFloatValue = ((Number) pair.b).floatValue();
                level2 = (performanceLevel7.getLevel() * fFloatValue) + level2;
                f2 += fFloatValue;
                performanceLevelW = performanceLevel6;
            }
            PerformanceLevel performanceLevel8 = performanceLevelW;
            int iFloor = f2 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 0 : (int) Math.floor(level2 / f2);
            String strB0 = CollectionsKt.b0(arrayList, null, null, null, new in.swiggy.android.perfkit.jankstats.i(7), 31);
            String str = (performanceLevel5 != null || performanceLevel2 == 0 || performanceLevel.getLevel() < PerformanceLevel.HIGH.getLevel() || performanceLevel2.getLevel() > PerformanceLevel.AVERAGE.getLevel()) ? "observedBw in score=" + performanceLevel5 : "observedBw omitted (strong link+idle pattern)";
            StringBuilder sbR = androidx.activity.a.r(iFloor, "NETWORK LEVEL: ", performanceLevel8.name(), " | flooredIndex=", " | parts=[");
            sbR.append(strB0);
            sbR.append("] | bw=");
            sbR.append(d4);
            androidx.compose.ui.unit.a.r(linkDownstreamBandwidthKbps, iCalculateSignalLevel, " dl=", " | signal=wifi:", sbR);
            sbR.append(" cell:");
            sbR.append(i3);
            sbR.append(" | ");
            sbR.append(str);
            b().c(sbR.toString());
            performanceLevel4 = performanceLevel8;
        } else {
            b().c("DEVICE HAS NO SUPPORTED NETWORK TRANSPORT");
            performanceLevel4 = PerformanceLevel.LOW;
        }
        NetworkProfile networkProfile = new NetworkProfile(networkAvailability, performanceLevel4);
        NetworkProfile networkProfile2 = (NetworkProfile) this.f61986h.getValue();
        if (!Intrinsics.e(networkProfile2, networkProfile)) {
            this.f61985g = networkProfile;
            q0 q0Var = this.f61986h;
            q0Var.getClass();
            q0Var.l(null, networkProfile);
            if (networkProfile2.getAvailability() != networkProfile.getAvailability()) {
                j jVar = this.f61962a;
                NetworkAvailability availability = networkProfile.getAvailability();
                availability.getClass();
                Map mapQ = androidx.compose.ui.unit.a.q("network_availability", availability.name());
                in.swiggy.android.commons.utils.w.e("SwiggyPerfProfilingUtil", "logNetworkAvailabilityChange: " + mapQ);
                ((in.swiggy.android.analytics.newrelic.b) jVar.f69783c).a("perf_profiling_network_availability_changed", mapQ);
            }
            b().c(w.n("NETWORK PROFILE: availability=", networkProfile.getAvailability().name(), " quality=", networkProfile.getQuality().name()));
        }
        return new in.swiggy.android.perfkit.perfprofiling.base.b(performanceLevel4);
    }
}
