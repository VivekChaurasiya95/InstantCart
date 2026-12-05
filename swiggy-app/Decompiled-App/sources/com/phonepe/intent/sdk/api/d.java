package com.phonepe.intent.sdk.api;

import android.view.View;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.juspay.hypersdk.services.HyperPaymentsServices;
import in.juspay.hypersdk.ui.HyperPaymentsCallback;
import in.swiggy.android.compose.screen.host.ig;
import in.swiggy.android.compose.screen.host.t7;
import in.swiggy.android.instamart_tooltip_kit.u;
import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;
import in.swiggy.android.widget.dish.compose.kit.s0;
import in.swiggy.swiggylytics.core.metadata.EventMetaDao;
import in.swiggy.swiggylytics.core.metadata.EventMetaTable;
import in.swiggy.swiggylytics.core.metadata.MetaStore;
import in.swiggy.swiggylytics.core.metadata.RoomDbEventMetadataTracker;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.b0;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25353a;
    public final /* synthetic */ long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f25354c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f25355d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f25356e;

    public /* synthetic */ d(HyperPaymentsServices hyperPaymentsServices, JSONObject jSONObject, long j2, JSONObject jSONObject2) {
        this.f25353a = 2;
        this.f25354c = hyperPaymentsServices;
        this.f25355d = jSONObject;
        this.b = j2;
        this.f25356e = jSONObject2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f25353a) {
            case 0:
                PhonePe.irjuc((AtomicBoolean) this.f25354c, this.b, (Long) this.f25355d, (CheckPhonePeAvailabilityCallback) this.f25356e);
                break;
            case 1:
                ((HyperPaymentsServices) this.f25354c).lambda$initiate$4(this.b, (JSONObject) this.f25355d, (HyperPaymentsCallback) this.f25356e);
                break;
            case 2:
                ((HyperPaymentsServices) this.f25354c).lambda$doProcess$11((JSONObject) this.f25355d, this.b, (JSONObject) this.f25356e);
                break;
            case 3:
                ig igVar = (ig) this.f25354c;
                s0 s0Var = (s0) this.f25355d;
                ToolTipTargetData toolTipTargetData = (ToolTipTargetData) this.f25356e;
                long j2 = this.b;
                String str = s0Var.f70954a;
                View view = igVar.f35080l;
                if (view != null && view.isShown() && view.hasWindowFocus() && !igVar.q && igVar.p == j2 && igVar.e(str) != null) {
                    BucketKey$BucketKeyValue bucketKey$BucketKeyValue = u.f54442a;
                    u.C(toolTipTargetData, new t7(2, igVar, str), igVar.f35070a, igVar.b);
                }
                break;
            default:
                MetaStore metaStore = (MetaStore) this.f25354c;
                RoomDbEventMetadataTracker roomDbEventMetadataTracker = (RoomDbEventMetadataTracker) this.f25355d;
                ArrayList<RoomDbEventMetadataTracker.PersistRecord> arrayList = (ArrayList) this.f25356e;
                long j3 = this.b;
                EventMetaDao eventMetaDaoMetaDao = metaStore.metaDao(roomDbEventMetadataTracker.b);
                ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new EventMetaTable(((RoomDbEventMetadataTracker.PersistRecord) it.next()).f85594a));
                }
                eventMetaDaoMetaDao.a(arrayList2);
                for (RoomDbEventMetadataTracker.PersistRecord persistRecord : arrayList) {
                    eventMetaDaoMetaDao.d(persistRecord.f85595c, persistRecord.f85596d, persistRecord.f85597e, j3, persistRecord.f85594a, persistRecord.b.name());
                }
                break;
        }
    }

    public /* synthetic */ d(long j2, Object obj, Object obj2, Object obj3, int i2) {
        this.f25353a = i2;
        this.f25354c = obj;
        this.b = j2;
        this.f25355d = obj2;
        this.f25356e = obj3;
    }

    public /* synthetic */ d(Object obj, Object obj2, Serializable serializable, long j2, int i2) {
        this.f25353a = i2;
        this.f25354c = obj;
        this.f25355d = obj2;
        this.f25356e = serializable;
        this.b = j2;
    }
}
