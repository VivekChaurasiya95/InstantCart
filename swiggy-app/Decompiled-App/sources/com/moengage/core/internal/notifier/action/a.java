package com.moengage.core.internal.notifier.action;

import com.moengage.core.internal.notifier.appstate.AppState;
import com.moengage.core.internal.notifier.state.SdkTrackingState;
import com.moengage.core.internal.notifier.state.UserState;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f24472a;
    public final com.moengage.core.internal.collection.impl.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f24473c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Enum f24474d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(SdkTrackingState sdkTrackingState, com.moengage.core.internal.collection.impl.a aVar) {
        this(false, aVar);
        this.f24473c = 2;
        sdkTrackingState.getClass();
        this.f24474d = sdkTrackingState;
    }

    public String toString() {
        int i2 = this.f24473c;
        com.moengage.core.internal.collection.impl.a aVar = this.b;
        boolean z = this.f24472a;
        Enum r6 = this.f24474d;
        switch (i2) {
            case 0:
                return "ActionData(action=" + ((Action) r6) + ", shouldHandleSync=" + z + ", data=" + aVar + ')';
            case 1:
                return "AppStateData(state=" + ((AppState) r6) + ", shouldHandleAsync=" + z + ", data=" + aVar + ')';
            case 2:
            default:
                return super.toString();
            case 3:
                return "UserStateData(state=" + ((UserState) r6) + ", shouldHandleAsync=" + z + ", data=" + aVar + ')';
        }
    }

    public a(boolean z, com.moengage.core.internal.collection.impl.a aVar) {
        this.f24472a = z;
        this.b = aVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(AppState appState, com.moengage.core.internal.collection.impl.a aVar) {
        this(true, aVar);
        this.f24473c = 1;
        appState.getClass();
        this.f24474d = appState;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(Action action, com.moengage.core.internal.collection.impl.a aVar) {
        this(true, aVar);
        this.f24473c = 0;
        action.getClass();
        this.f24474d = action;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(UserState userState, boolean z, com.moengage.core.internal.collection.impl.a aVar) {
        this(z, aVar);
        this.f24473c = 3;
        userState.getClass();
        this.f24474d = userState;
    }
}
