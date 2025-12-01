package dev.chearcode.servlet;

import dev.chearcode.dto.CreateMatchRequestDto;
import dev.chearcode.exception.ValidationException;
import dev.chearcode.service.OngoingMatchService;
import dev.chearcode.service.OngoingMatchServiceImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;

import java.io.IOException;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

@WebServlet("/new-match")
public class NewMatchServlet extends BaseServlet {
    private static final String PAGE_NAME = "new-match";
    private static final String REDIRECT_SUB_PATH = "match-score";
    private Validator validator;
    private OngoingMatchService ongoingMatchService;

    @Override
    protected void injectDependencies() {
        this.validator = getBean(Validator.class);
        this.ongoingMatchService = getBean(OngoingMatchServiceImpl.class);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        forwardTo(PAGE_NAME, req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String firstPlayerName = req.getParameter("firstPlayerName");
        String secondPlayerName = req.getParameter("secondPlayerName");

        CreateMatchRequestDto requestDto = new CreateMatchRequestDto(firstPlayerName, secondPlayerName);

        validate(requestDto);

        UUID matchId = ongoingMatchService.create(requestDto);

        setAttribute("firstPlayerName", firstPlayerName, req);
        setAttribute("secondPlayerName", secondPlayerName, req);

        redirectTo(REDIRECT_SUB_PATH, Map.of("uuid", matchId), req, resp);
    }

    private void setAttribute(String attribute, String value, HttpServletRequest req) {
        req.setAttribute(attribute, value != null ? value : "");
    }

    private void validate(CreateMatchRequestDto requestDto) {
        Set<ConstraintViolation<CreateMatchRequestDto>> violations = validator.validate(requestDto);
        if (!violations.isEmpty()) {
            throw new ValidationException(violations);
        }
    }
}
