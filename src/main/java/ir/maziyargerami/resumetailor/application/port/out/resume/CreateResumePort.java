package ir.maziyargerami.resumetailor.application.port.out.resume;

import java.io.File;
import java.util.Map;

public interface CreateResumePort {

    File compile(Map<String, File> files);
}
