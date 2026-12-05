package in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare.custom;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import java.util.List;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class g extends a {

    @NotNull
    public static final f Companion = new f();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Regex f65847g = new Regex("[sS]tory");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f65848d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Uri f65849e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f65850f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(Context context, Uri uri, String str) {
        super(context);
        uri.getClass();
        str.getClass();
        this.f65848d = context;
        this.f65849e = uri;
        this.f65850f = str;
    }

    @Override // in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare.custom.h
    public final Intent b() {
        if (this.f65836a == null) {
            Intent intent = new Intent("com.facebook.stories.ADD_TO_STORY");
            Uri uri = this.f65849e;
            intent.setDataAndType(uri, "image/png");
            intent.setFlags(1);
            intent.putExtra("com.facebook.platform.extra.APPLICATION_ID", this.f65850f);
            intent.setPackage("com.facebook.katana");
            Context context = this.f65848d;
            ResolveInfo resolveInfoResolveActivity = context.getPackageManager().resolveActivity(intent, 0);
            if (resolveInfoResolveActivity != null) {
                e(resolveInfoResolveActivity);
                this.f65836a = intent;
            } else {
                Intent intent2 = new Intent("android.intent.action.SEND");
                List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent2, 0);
                listQueryIntentActivities.getClass();
                for (ResolveInfo resolveInfo : listQueryIntentActivities) {
                    CharSequence charSequenceLoadLabel = resolveInfo.loadLabel(this.f65837c);
                    charSequenceLoadLabel.getClass();
                    if (f65847g.a(charSequenceLoadLabel)) {
                        e(resolveInfo);
                        intent2.putExtra("android.intent.extra.STREAM", uri);
                        intent2.setComponent(new ComponentName("com.facebook.katana", resolveInfo.activityInfo.name));
                        this.f65836a = intent2;
                    }
                }
            }
        }
        return this.f65836a;
    }

    @Override // in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare.custom.h
    public final String c() {
        return "Facebook";
    }

    @Override // in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare.custom.h
    public final String d() {
        return "Story";
    }
}
