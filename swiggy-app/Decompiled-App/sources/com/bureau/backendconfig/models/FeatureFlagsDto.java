package com.bureau.backendconfig.models;

import androidx.annotation.Keep;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b$\b\u0007\u0018\u00002\u00020\u0001BÑ\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#¢\u0006\u0002\u0010$R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u001b¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0013\u0010 \u001a\u0004\u0018\u00010!¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0013\u0010\"\u001a\u0004\u0018\u00010#¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b?\u0010@R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\bA\u0010BR\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u001f¢\u0006\b\n\u0000\u001a\u0004\bC\u0010DR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\bE\u0010F¨\u0006G"}, d2 = {"Lcom/bureau/backendconfig/models/FeatureFlagsDto;", "", "cdri", "Lcom/bureau/backendconfig/models/CdriDto;", "imldth", "Lcom/bureau/backendconfig/models/ImldthDto;", "sc", "Lcom/bureau/backendconfig/models/ScDto;", "skist", "Lcom/bureau/backendconfig/models/SkistDto;", "ixbp", "Lcom/bureau/backendconfig/models/IxbpDto;", "msp", "Lcom/bureau/backendconfig/models/MspDto;", "spr", "Lcom/bureau/backendconfig/models/SprDto;", "sa", "Lcom/bureau/backendconfig/models/SaDto;", "ntz", "Lcom/bureau/backendconfig/models/NtzDto;", "gpu", "Lcom/bureau/backendconfig/models/GpuDto;", "ibe", "Lcom/bureau/backendconfig/models/IbeDto;", "iadce", "Lcom/bureau/backendconfig/models/IadceDto;", "igdce", "Lcom/bureau/backendconfig/models/IgdceDto;", "ialdce", "Lcom/bureau/backendconfig/models/IaldceDto;", "sks", "Lcom/bureau/backendconfig/models/SksDto;", "igfpid", "Lcom/bureau/backendconfig/models/IgfpidDto;", "itsH", "Lcom/bureau/backendconfig/models/ItsHDto;", "(Lcom/bureau/backendconfig/models/CdriDto;Lcom/bureau/backendconfig/models/ImldthDto;Lcom/bureau/backendconfig/models/ScDto;Lcom/bureau/backendconfig/models/SkistDto;Lcom/bureau/backendconfig/models/IxbpDto;Lcom/bureau/backendconfig/models/MspDto;Lcom/bureau/backendconfig/models/SprDto;Lcom/bureau/backendconfig/models/SaDto;Lcom/bureau/backendconfig/models/NtzDto;Lcom/bureau/backendconfig/models/GpuDto;Lcom/bureau/backendconfig/models/IbeDto;Lcom/bureau/backendconfig/models/IadceDto;Lcom/bureau/backendconfig/models/IgdceDto;Lcom/bureau/backendconfig/models/IaldceDto;Lcom/bureau/backendconfig/models/SksDto;Lcom/bureau/backendconfig/models/IgfpidDto;Lcom/bureau/backendconfig/models/ItsHDto;)V", "getCdri", "()Lcom/bureau/backendconfig/models/CdriDto;", "getGpu", "()Lcom/bureau/backendconfig/models/GpuDto;", "getIadce", "()Lcom/bureau/backendconfig/models/IadceDto;", "getIaldce", "()Lcom/bureau/backendconfig/models/IaldceDto;", "getIbe", "()Lcom/bureau/backendconfig/models/IbeDto;", "getIgdce", "()Lcom/bureau/backendconfig/models/IgdceDto;", "getIgfpid", "()Lcom/bureau/backendconfig/models/IgfpidDto;", "getImldth", "()Lcom/bureau/backendconfig/models/ImldthDto;", "getItsH", "()Lcom/bureau/backendconfig/models/ItsHDto;", "getIxbp", "()Lcom/bureau/backendconfig/models/IxbpDto;", "getMsp", "()Lcom/bureau/backendconfig/models/MspDto;", "getNtz", "()Lcom/bureau/backendconfig/models/NtzDto;", "getSa", "()Lcom/bureau/backendconfig/models/SaDto;", "getSc", "()Lcom/bureau/backendconfig/models/ScDto;", "getSkist", "()Lcom/bureau/backendconfig/models/SkistDto;", "getSks", "()Lcom/bureau/backendconfig/models/SksDto;", "getSpr", "()Lcom/bureau/backendconfig/models/SprDto;", "backendconfig_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FeatureFlagsDto {
    private final CdriDto cdri;
    private final GpuDto gpu;
    private final IadceDto iadce;
    private final IaldceDto ialdce;
    private final IbeDto ibe;
    private final IgdceDto igdce;
    private final IgfpidDto igfpid;
    private final ImldthDto imldth;
    private final ItsHDto itsH;
    private final IxbpDto ixbp;
    private final MspDto msp;
    private final NtzDto ntz;
    private final SaDto sa;
    private final ScDto sc;
    private final SkistDto skist;
    private final SksDto sks;
    private final SprDto spr;

    public /* synthetic */ FeatureFlagsDto(CdriDto cdriDto, ImldthDto imldthDto, ScDto scDto, SkistDto skistDto, IxbpDto ixbpDto, MspDto mspDto, SprDto sprDto, SaDto saDto, NtzDto ntzDto, GpuDto gpuDto, IbeDto ibeDto, IadceDto iadceDto, IgdceDto igdceDto, IaldceDto ialdceDto, SksDto sksDto, IgfpidDto igfpidDto, ItsHDto itsHDto, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : cdriDto, (i2 & 2) != 0 ? null : imldthDto, (i2 & 4) != 0 ? null : scDto, (i2 & 8) != 0 ? null : skistDto, (i2 & 16) != 0 ? null : ixbpDto, (i2 & 32) != 0 ? null : mspDto, (i2 & 64) != 0 ? null : sprDto, (i2 & 128) != 0 ? null : saDto, (i2 & 256) != 0 ? null : ntzDto, (i2 & 512) != 0 ? null : gpuDto, (i2 & 1024) != 0 ? null : ibeDto, (i2 & Barcode.FORMAT_PDF417) != 0 ? null : iadceDto, (i2 & 4096) != 0 ? null : igdceDto, (i2 & 8192) != 0 ? null : ialdceDto, (i2 & 16384) != 0 ? null : sksDto, (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? null : igfpidDto, (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? null : itsHDto);
    }

    public final CdriDto getCdri() {
        return this.cdri;
    }

    public final GpuDto getGpu() {
        return this.gpu;
    }

    public final IadceDto getIadce() {
        return this.iadce;
    }

    public final IaldceDto getIaldce() {
        return this.ialdce;
    }

    public final IbeDto getIbe() {
        return this.ibe;
    }

    public final IgdceDto getIgdce() {
        return this.igdce;
    }

    public final IgfpidDto getIgfpid() {
        return this.igfpid;
    }

    public final ImldthDto getImldth() {
        return this.imldth;
    }

    public final ItsHDto getItsH() {
        return this.itsH;
    }

    public final IxbpDto getIxbp() {
        return this.ixbp;
    }

    public final MspDto getMsp() {
        return this.msp;
    }

    public final NtzDto getNtz() {
        return this.ntz;
    }

    public final SaDto getSa() {
        return this.sa;
    }

    public final ScDto getSc() {
        return this.sc;
    }

    public final SkistDto getSkist() {
        return this.skist;
    }

    public final SksDto getSks() {
        return this.sks;
    }

    public final SprDto getSpr() {
        return this.spr;
    }

    public FeatureFlagsDto(CdriDto cdriDto, ImldthDto imldthDto, ScDto scDto, SkistDto skistDto, IxbpDto ixbpDto, MspDto mspDto, SprDto sprDto, SaDto saDto, NtzDto ntzDto, GpuDto gpuDto, IbeDto ibeDto, IadceDto iadceDto, IgdceDto igdceDto, IaldceDto ialdceDto, SksDto sksDto, IgfpidDto igfpidDto, ItsHDto itsHDto) {
        this.cdri = cdriDto;
        this.imldth = imldthDto;
        this.sc = scDto;
        this.skist = skistDto;
        this.ixbp = ixbpDto;
        this.msp = mspDto;
        this.spr = sprDto;
        this.sa = saDto;
        this.ntz = ntzDto;
        this.gpu = gpuDto;
        this.ibe = ibeDto;
        this.iadce = iadceDto;
        this.igdce = igdceDto;
        this.ialdce = ialdceDto;
        this.sks = sksDto;
        this.igfpid = igfpidDto;
        this.itsH = itsHDto;
    }

    public FeatureFlagsDto() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 131071, null);
    }
}
