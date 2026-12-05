package in.swiggy.android.track.v4.fragment;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f66835a;
    public final /* synthetic */ TrackOrderFragmentV4 b;

    public /* synthetic */ g(TrackOrderFragmentV4 trackOrderFragmentV4, int i2) {
        this.f66835a = i2;
        this.b = trackOrderFragmentV4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f66835a;
        TrackOrderFragmentV4 trackOrderFragmentV4 = this.b;
        switch (i2) {
            case 0:
                int i3 = TrackOrderFragmentV4.i2;
                if (trackOrderFragmentV4.isAdded() && trackOrderFragmentV4.getView() != null) {
                    trackOrderFragmentV4.H1();
                    break;
                }
                break;
            default:
                int i4 = TrackOrderFragmentV4.i2;
                if (trackOrderFragmentV4.getView() != null) {
                    trackOrderFragmentV4.E1(trackOrderFragmentV4.c2);
                    break;
                }
                break;
        }
    }
}
