package androidx.core.app;

import android.app.Notification;
import android.graphics.drawable.Icon;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class o0 {
    public static void a(Notification.ProgressStyle progressStyle, int i2) {
        progressStyle.setProgress(i2);
    }

    public static void b(Notification.ProgressStyle progressStyle, Icon icon) {
        progressStyle.setProgressEndIcon(icon);
    }

    public static void c(Notification.ProgressStyle progressStyle, boolean z) {
        progressStyle.setProgressIndeterminate(z);
    }

    public static void d(Notification.ProgressStyle progressStyle, List<p0> list) {
        for (p0 p0Var : list) {
            progressStyle.addProgressPoint(new Notification.ProgressStyle.Point(p0Var.f9648a).setColor(p0Var.f9649c).setId(p0Var.b));
        }
    }

    public static void e(Notification.ProgressStyle progressStyle, List<q0> list) {
        for (q0 q0Var : list) {
            progressStyle.addProgressSegment(new Notification.ProgressStyle.Segment(q0Var.f9652a).setColor(q0Var.f9653c).setId(q0Var.b));
        }
    }

    public static void f(Notification.ProgressStyle progressStyle, Icon icon) {
        progressStyle.setProgressStartIcon(icon);
    }

    public static void g(Notification.ProgressStyle progressStyle, Icon icon) {
        progressStyle.setProgressTrackerIcon(icon);
    }

    public static void h(Notification.ProgressStyle progressStyle, boolean z) {
        progressStyle.setStyledByProgress(z);
    }
}
