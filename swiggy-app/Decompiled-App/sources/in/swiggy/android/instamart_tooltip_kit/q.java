package in.swiggy.android.instamart_tooltip_kit;

import android.content.SharedPreferences;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.bumptech.glide.load.engine.GlideException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class q implements com.bumptech.glide.request.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f54410a;
    public final /* synthetic */ androidx.concurrent.futures.q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f54411c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SharedPreferences f54412d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AtomicInteger f54413e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f54414f;

    public q(List list, androidx.concurrent.futures.q qVar, String str, SharedPreferences sharedPreferences, AtomicInteger atomicInteger, List list2) {
        this.f54410a = list;
        this.b = qVar;
        this.f54411c = str;
        this.f54412d = sharedPreferences;
        this.f54413e = atomicInteger;
        this.f54414f = list2;
    }

    @Override // com.bumptech.glide.request.f
    public final boolean i(GlideException glideException, Object obj, com.bumptech.glide.request.target.i iVar, boolean z) {
        String name;
        if (q.class.isAnonymousClass()) {
            name = q.class.getName();
            if (name.length() > 23) {
                name = name.substring(name.length() - 23, name.length());
            }
        } else {
            name = q.class.getSimpleName();
            if (name.length() > 23) {
                name = name.substring(0, 23);
            }
        }
        in.swiggy.android.commons.utils.w.l(name, glideException);
        List list = this.f54410a;
        list.getClass();
        List list2 = this.f54410a;
        String str = this.f54411c;
        SharedPreferences sharedPreferences = this.f54412d;
        synchronized (list) {
            list2.remove(str);
            BucketKey$BucketKeyValue bucketKey$BucketKeyValue = u.f54442a;
            ArrayList arrayList = new ArrayList(list2);
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putStringSet("prefetched_menu_search_tooltip_asset_urls", CollectionsKt.I0(arrayList));
            editorEdit.apply();
        }
        kotlinx.coroutines.n.h(this.b, null);
        return true;
    }

    @Override // com.bumptech.glide.request.f
    public final boolean k(Object obj, Object obj2, com.bumptech.glide.request.target.i iVar, DataSource dataSource, boolean z) {
        List list = this.f54410a;
        list.getClass();
        List list2 = this.f54410a;
        String str = this.f54411c;
        synchronized (list) {
            list2.add(str);
        }
        if (this.f54413e.incrementAndGet() != this.f54414f.size()) {
            return false;
        }
        List list3 = this.f54410a;
        list3.getClass();
        SharedPreferences sharedPreferences = this.f54412d;
        List list4 = this.f54410a;
        synchronized (list3) {
            BucketKey$BucketKeyValue bucketKey$BucketKeyValue = u.f54442a;
            ArrayList arrayList = new ArrayList(list4);
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putStringSet("prefetched_menu_search_tooltip_asset_urls", CollectionsKt.I0(arrayList));
            editorEdit.apply();
        }
        return false;
    }
}
