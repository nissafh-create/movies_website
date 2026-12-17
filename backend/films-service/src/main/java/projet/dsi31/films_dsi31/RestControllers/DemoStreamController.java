package projet.dsi31.films_dsi31.RestControllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/stream")
@CrossOrigin
public class DemoStreamController {

    @GetMapping("/demo/{videoKey}")
    public ResponseEntity<Void> streamDemo(@PathVariable("videoKey") String videoKey) {
        String sampleUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/BigBuckBunny.mp4";
        if (videoKey != null && videoKey.hashCode() % 2 == 0) {
            sampleUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/Sintel.mp4";
        }
        return ResponseEntity.status(HttpStatus.FOUND)
                .location(URI.create(sampleUrl))
                .build();
    }
}
