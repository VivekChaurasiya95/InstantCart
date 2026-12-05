package in.swiggy.android.dogallery.ui.gallery.tab;

import androidx.compose.foundation.gestures.v;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.i;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.MediaCardData;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends i {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public List f47121l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public v f47122m;
    public BusinessLine n;

    @Override // androidx.recyclerview.widget.v0
    public final int e() {
        return this.f47121l.size();
    }

    @Override // androidx.viewpager2.adapter.i
    public final Fragment y(int i2) {
        int i3 = DineoutGalleryTabFragment.C0;
        List<Media> mediaFiles = ((MediaCardData) this.f47121l.get(i2)).getMediaFiles();
        BusinessLine businessLine = this.n;
        v vVar = this.f47122m;
        mediaFiles.getClass();
        businessLine.getClass();
        DineoutGalleryTabFragment dineoutGalleryTabFragment = new DineoutGalleryTabFragment();
        dineoutGalleryTabFragment.c0 = mediaFiles;
        dineoutGalleryTabFragment.p0 = businessLine;
        dineoutGalleryTabFragment.A0 = vVar;
        return dineoutGalleryTabFragment;
    }
}
