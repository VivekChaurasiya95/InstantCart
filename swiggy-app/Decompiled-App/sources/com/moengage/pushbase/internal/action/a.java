package com.moengage.pushbase.internal.action;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24669a;
    public final /* synthetic */ com.moengage.pushbase.model.action.a b;

    public /* synthetic */ a(com.google.android.gms.dynamic.d dVar, com.moengage.pushbase.model.action.a aVar, int i2) {
        this.f24669a = i2;
        this.b = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f24669a;
        com.moengage.pushbase.model.action.a aVar = this.b;
        switch (i2) {
            case 0:
                return "PushBase_9.5.0_ActionHandler onActionPerformed() : " + aVar;
            case 1:
                return "PushBase_9.5.0_ActionHandler trackAction() : Action: " + aVar;
            case 2:
                return "PushBase_9.5.0_ActionHandler navigationAction() : Navigation action " + aVar;
            case 3:
                return "PushBase_9.5.0_ActionHandler snoozeAction() : Action: " + aVar;
            case 4:
                return "PushBase_9.5.0_ActionHandler remindLaterAction() : Remind Later action: " + aVar;
            case 5:
                return "PushBase_9.5.0_ActionHandler customAction() : Action: " + aVar;
            case 6:
                return "PushBase_9.5.0_ActionHandler shareAction() : Action: " + aVar;
            case 7:
                return "PushBase_9.5.0_ActionHandler copyAction() : Action: " + aVar;
            case 8:
                StringBuilder sb = new StringBuilder("PushBase_9.5.0_ActionHandler dismissAction() : Dismissing notification with tag : ");
                sb.append((String) null);
                return sb.toString();
            default:
                return "PushBase_9.5.0_ActionHandler callAction() : Action: " + aVar;
        }
    }
}
