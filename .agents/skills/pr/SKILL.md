---
name: pr
description: GitHub CLI `gh`를 사용해 현재 브랜치의 변경 사항으로 Pull Request를 생성합니다. 사용자가 PR 생성을 요청했을 때 사용합니다.
---

# GitHub Pull Request 생성

현재 작업 브랜치의 변경을 검토 가능한 GitHub Pull Request로 만듭니다.

- `git status --short --branch`, 현재 브랜치, upstream, `gh repo view`를 확인합니다. 기본 브랜치나 대상 저장소가 불명확하면 임의로 선택하지 않습니다.
- 변경 사항과 커밋을 검토해 PR 범위가 요청된 작업과 일치하는지 확인합니다. 민감 정보나 의도하지 않은 파일이 포함되면 안전하게 제외할 수 있을 때만 진행하고, 분리할 수 없다면 중단합니다.
- 기본 대상 브랜치는 저장소의 기본 브랜치로 합니다. 사용자가 base, 제목, 본문을 지정했다면 우선 반영합니다. 그렇지 않으면 diff와 커밋을 바탕으로 짧은 제목과 변경 내용 및 검증 결과를 담은 본문을 작성합니다.
- `gh auth status`와 `gh pr list`로 인증 및 중복 PR 여부를 확인합니다. 동일한 head/base 조합의 PR이 이미 있으면 새 PR 대신 기존 PR URL을 안내합니다.
- 원격에 현재 브랜치가 없거나 최신 커밋이 push되지 않았다면 PR 생성을 위해 해당 브랜치만 push합니다. push 전에 대상 remote와 브랜치를 확인하고, 강제 push나 다른 브랜치 변경은 하지 않습니다.
- `gh pr create --base <base> --head <branch> --title "..." --body "..."`로 생성하고, 성공 결과에서 PR 번호와 URL을 확인해 보고합니다. 실패 시 성공한 것으로 간주하지 않습니다.
- 이 스킬은 PR 생성에만 사용합니다. 코드 수정, 추가 커밋, 병합은 별도로 요청되지 않는 한 수행하지 않습니다.
