package androidx.compose.ui.platform;

import android.content.Context;
import android.view.GestureDetector;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class q1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f8122a;
    public int b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f8123c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final GestureDetector f8124d;

    public q1(Context context, Function1 function1) {
        this.f8122a = function1;
        this.f8124d = new GestureDetector(context, new p1(this));
    }
}
