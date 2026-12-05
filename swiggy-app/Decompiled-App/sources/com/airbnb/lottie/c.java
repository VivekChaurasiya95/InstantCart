package com.airbnb.lottie;

import android.content.Context;
import android.content.SharedPreferences;
import android.provider.Settings;
import in.swiggy.android.services.ChatBubbleService;
import in.swiggy.swiggylytics.core.jobs.EventWorkersCommonTask;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements in.swiggy.android.tejas.oldapi.d, io.reactivex.functions.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f14139a;

    public /* synthetic */ c(Context context) {
        this.f14139a = context;
    }

    @Override // io.reactivex.functions.b
    public void accept(Object obj) {
        androidx.work.d0 d0Var = (androidx.work.d0) obj;
        if (d0Var != null) {
            ConcurrentHashMap concurrentHashMap = EventWorkersCommonTask.f85571a;
            EventWorkersCommonTask.d(this.f14139a, "period_event_sync_worker", d0Var.b.name());
        }
    }

    @Override // in.swiggy.android.tejas.oldapi.d
    public void g(Object obj) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutString;
        in.swiggy.android.tejas.apiServices.f fVar = ChatBubbleService.y;
        in.swiggy.android.tejas.feature.chathead.models.b bVar = (in.swiggy.android.tejas.feature.chathead.models.b) ((in.swiggy.android.tejas.commons.api.models.a) obj).getData();
        in.swiggy.android.feature.chatbubble.a.d(bVar != null ? bVar.getAggregation() : null);
        SharedPreferences sharedPreferences = ChatBubbleService.z;
        if (sharedPreferences != null && (editorEdit = sharedPreferences.edit()) != null && (editorPutString = editorEdit.putString("multi_chat_data", kotlin.jvm.internal.m.t().c(in.swiggy.android.feature.chatbubble.a.a()))) != null) {
            editorPutString.apply();
        }
        Context context = this.f14139a;
        if (Settings.canDrawOverlays(context)) {
            com.facebook.appevents.cloudbridge.c.H(context);
        }
    }
}
