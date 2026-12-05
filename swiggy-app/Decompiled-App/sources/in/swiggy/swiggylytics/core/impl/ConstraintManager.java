package in.swiggy.swiggylytics.core.impl;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import in.swiggy.swiggylytics.core.interfaces.IConstraintManager;
import in.swiggy.swiggylytics.core.metadata.DbEntryReason;
import in.swiggy.swiggylytics.core.models.Event;
import in.swiggy.swiggylytics.core.models.enums.EventType;
import in.swiggy.swiggylytics.core.models.enums.NetworkType;
import in.swiggy.swiggylytics.core.models.enums.QualifyLevel;
import in.swiggy.swiggylytics.core.utils.A14Extentions;
import in.swiggy.swiggylytics.core.utils.NetworkStateUtils;

/* JADX INFO: loaded from: classes3.dex */
public class ConstraintManager implements IConstraintManager {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static ConstraintManager f85459j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static ConfigManager f85460k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f85461a;
    public NetworkStateUtils b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f85462c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public BroadcastReceiver f85463d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f85464e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f85465f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f85466g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f85467h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f85468i;

    @Override // in.swiggy.swiggylytics.core.interfaces.IConstraintManager
    public final void a(boolean z) {
        this.f85467h = z;
    }

    @Override // in.swiggy.swiggylytics.core.interfaces.IConstraintManager
    public final boolean b(Event event) {
        EventType eventType;
        if (event == null) {
            return false;
        }
        QualifyLevel qualifyLevelH = h(event);
        if (qualifyLevelH == QualifyLevel.DATABASE_ONLY) {
            return true;
        }
        return (qualifyLevelH != QualifyLevel.REALTIME_ONLY || (eventType = event.f85621g) == EventType.RealTime || eventType == EventType.NonConfig) ? false : true;
    }

    @Override // in.swiggy.swiggylytics.core.interfaces.IConstraintManager
    public final boolean c(Event event) {
        QualifyLevel qualifyLevelH;
        EventType eventType;
        if (event == null || (qualifyLevelH = h(event)) == QualifyLevel.HOLD || qualifyLevelH == QualifyLevel.DATABASE_ONLY) {
            return false;
        }
        return qualifyLevelH != QualifyLevel.REALTIME_ONLY || (eventType = event.f85621g) == EventType.RealTime || eventType == EventType.NonConfig;
    }

    @Override // in.swiggy.swiggylytics.core.interfaces.IConstraintManager
    public final boolean d(Event event) {
        EventType eventType = event.f85621g;
        if (eventType == EventType.RealTime) {
            return this.f85465f;
        }
        return eventType == EventType.Batched ? this.f85466g : this.f85467h;
    }

    @Override // in.swiggy.swiggylytics.core.interfaces.IConstraintManager
    public final DbEntryReason e(Event event) {
        if (event == null || event.f85621g != EventType.NonConfig || this.f85468i) {
            return this.f85462c < f85460k.m() ? DbEntryReason.LOW_BATTERY : DbEntryReason.CONSTRAINT_OTHER;
        }
        return DbEntryReason.NON_CONFIG_DB_FIRST;
    }

    @Override // in.swiggy.swiggylytics.core.interfaces.IConstraintManager
    public final void f(boolean z) {
        this.f85466g = z;
    }

    @Override // in.swiggy.swiggylytics.core.interfaces.IConstraintManager
    public final void g(boolean z) {
        this.f85465f = z;
    }

    public final QualifyLevel h(Event event) {
        i();
        if (event.f85621g == EventType.NonConfig && !this.f85468i) {
            return QualifyLevel.DATABASE_ONLY;
        }
        QualifyLevel[] qualifyLevelArrValues = QualifyLevel.values();
        QualifyLevel qualifyLevel = (this.b == null || NetworkStateUtils.a(this.f85461a) == NetworkType.NOT_CONNECTED) ? QualifyLevel.HOLD : QualifyLevel.ALL;
        int[] iArr = {qualifyLevel.ordinal(), (this.f85462c < f85460k.m() ? QualifyLevel.DATABASE_ONLY : QualifyLevel.ALL).ordinal(), QualifyLevel.ALL.ordinal()};
        int i2 = Integer.MIN_VALUE;
        for (int i3 = 0; i3 < 3; i3++) {
            int i4 = iArr[i3];
            if (i4 > i2) {
                i2 = i4;
            }
        }
        return qualifyLevelArrValues[i2];
    }

    public final void i() {
        if (this.f85464e) {
            return;
        }
        try {
            A14Extentions.a(this.f85461a, this.f85463d, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            this.f85464e = true;
        } catch (Exception unused) {
        }
    }
}
