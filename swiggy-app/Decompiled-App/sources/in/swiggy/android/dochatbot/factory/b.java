package in.swiggy.android.dochatbot.factory;

import androidx.work.impl.model.p;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dochatbot.events.f;
import in.swiggy.android.dochatbot.viewmodels.g;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.viewmodelfactoryutils.e;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlin.collections.x0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.b f45523a;
    public final dagger.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f45524c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f45525d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f45526e;

    public b(dagger.b bVar, dagger.b bVar2, f fVar, k kVar, String str) {
        bVar.getClass();
        bVar2.getClass();
        fVar.getClass();
        kVar.getClass();
        str.getClass();
        this.f45523a = bVar;
        this.b = bVar2;
        this.f45524c = fVar;
        this.f45525d = kVar;
        this.f45526e = str;
    }

    @Override // in.swiggy.android.viewmodelfactoryutils.e
    public final Set a() {
        return x0.b(q.a(in.swiggy.android.tejas.feature.bot.b.class));
    }

    @Override // in.swiggy.android.viewmodelfactoryutils.e
    public final in.swiggy.android.mvvm.base.a c(int i2, ListingCardEntity listingCardEntity, List list, HashMap map, BusinessLine businessLine, Function0 function0, HashMap map2) {
        listingCardEntity.getClass();
        list.getClass();
        businessLine.getClass();
        if (!(listingCardEntity instanceof in.swiggy.android.tejas.feature.bot.b)) {
            return null;
        }
        in.swiggy.android.tejas.feature.bot.b bVar = (in.swiggy.android.tejas.feature.bot.b) listingCardEntity;
        int i3 = a.f45522a[bVar.a().d().ordinal()];
        if (i3 == 1) {
            g gVar = new g(bVar, businessLine);
            this.b.injectMembers(gVar);
            return gVar;
        }
        if (i3 != 2) {
            p.j();
            return null;
        }
        in.swiggy.android.dochatbot.viewmodels.e eVar = new in.swiggy.android.dochatbot.viewmodels.e(this.f45526e, bVar, this.f45524c, i2, this.f45525d);
        this.f45523a.injectMembers(eVar);
        return eVar;
    }
}
