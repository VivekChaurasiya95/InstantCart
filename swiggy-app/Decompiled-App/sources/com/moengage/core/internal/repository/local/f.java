package com.moengage.core.internal.repository.local;

import androidx.camera.camera2.internal.l;
import androidx.compose.ui.node.c1;
import com.google.mlkit.genai.common.GenAiException;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24517a;
    public final /* synthetic */ c1 b;

    public /* synthetic */ f(c1 c1Var, int i2) {
        this.f24517a = i2;
        this.b = c1Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f24517a;
        c1 c1Var = this.b;
        switch (i2) {
            case 0:
                return l.v(new StringBuilder(), (String) c1Var.f7783g, " deleteBatch() : ");
            case 1:
                return l.v(new StringBuilder(), (String) c1Var.f7783g, " getBatchEntities() : ");
            case 2:
                return l.v(new StringBuilder(), (String) c1Var.f7783g, " getBatchEntities() : ");
            case 3:
                return l.v(new StringBuilder(), (String) c1Var.f7783g, " getBatchEntities() : ");
            case 4:
                return l.v(new StringBuilder(), (String) c1Var.f7783g, " getAttributeByName() : ");
            case 5:
                return l.v(new StringBuilder(), (String) c1Var.f7783g, " hasDataPoints() : ");
            case 6:
                return l.v(new StringBuilder(), (String) c1Var.f7783g, " hasDataPoints() : ");
            case 7:
                return l.v(new StringBuilder(), (String) c1Var.f7783g, " getUserSessionEntity(): ");
            case 8:
                return l.v(new StringBuilder(), (String) c1Var.f7783g, " updateBatchNumber() : ");
            case 9:
                return l.v(new StringBuilder(), (String) c1Var.f7783g, " getDeviceAttributeByName() : ");
            case 10:
                return l.v(new StringBuilder(), (String) c1Var.f7783g, " addOrUpdateDeviceAttribute() : Updating device attribute");
            case 11:
                return l.v(new StringBuilder(), (String) c1Var.f7783g, " getCurrentUserId() : Generating new unique-id");
            case 12:
                return l.v(new StringBuilder(), (String) c1Var.f7783g, " addOrUpdateDeviceAttribute() : Add device attribute");
            case 13:
                return l.v(new StringBuilder(), (String) c1Var.f7783g, " addOrUpdateDeviceAttribute() : ");
            case 14:
                return l.v(new StringBuilder(), (String) c1Var.f7783g, " getDataPoints() : ");
            case 15:
                return l.v(new StringBuilder(), (String) c1Var.f7783g, " getDataPoints() : Empty Cursor");
            case 16:
                return l.v(new StringBuilder(), (String) c1Var.f7783g, " getDataPoints() : ");
            case 17:
                return l.v(new StringBuilder(), (String) c1Var.f7783g, " writeBatch() : ");
            case 18:
                return l.v(new StringBuilder(), (String) c1Var.f7783g, " addEvent(): ");
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return l.v(new StringBuilder(), (String) c1Var.f7783g, " getCurrentUserId() : unique-id present in DB");
            case 20:
                return l.v(new StringBuilder(), (String) c1Var.f7783g, " deleteInteractionData() : Deleting datapoints");
            case 21:
                return l.v(new StringBuilder(), (String) c1Var.f7783g, " deleteInteractionData() : ");
            case 22:
                return l.v(new StringBuilder(), (String) c1Var.f7783g, " storeUserSession(): ");
            case 23:
                return l.v(new StringBuilder(), (String) c1Var.f7783g, " removeExpiredData() : Deleting expired data");
            case 24:
                return l.v(new StringBuilder(), (String) c1Var.f7783g, " removeExpiredData() : ");
            case 25:
                return l.v(new StringBuilder(), (String) c1Var.f7783g, " getCurrentUserId() : reading unique id from shared preference.");
            case 26:
                return l.v(new StringBuilder(), (String) c1Var.f7783g, " getCurrentUserId() : generating unique id from fallback, something went wrong.");
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return l.v(new StringBuilder(), (String) c1Var.f7783g, " getPendingBatchCount() : ");
            case 28:
                return l.v(new StringBuilder(), (String) c1Var.f7783g, " getPendingBatchCount() : ");
            default:
                return l.v(new StringBuilder(), (String) c1Var.f7783g, " getUserUniqueId() : ");
        }
    }
}
